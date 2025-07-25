import { useState, useEffect} from "react";
import { Link, useNavigate } from "react-router-dom";
import { jwtDecode } from "jwt-decode";
import "./css/DonateABook.css";

function DonateBook() {
    // State Variables
    const [searchTerm, setSearchTerm] = useState("");
    const [books, setBooks] = useState([]);
    const [libraries, setLibraries] = useState([]);
    const [libraryId, setLibraryId] = useState("");
    const [appUserId, setAppUserId] = useState("");
    const [errors, setErrors] = useState("");
    const url = "http://localhost:8080/api/donation"
    const navigate = useNavigate();

    const token = localStorage.getItem("jwt_token");
    
    // Method for handling changes to the search area form field
    const handleChange = (event) => {
        setSearchTerm(event.target.value);
    }

    //headers for get requests
    const getInit = {
            headers:{
                "Content-Type":"application/json",
                Authorization:`Bearer ${token}`
            }
        }

    useEffect(() =>{
        //gets the libraries for the select input
        fetch("http://localhost:8080/api/library", getInit)
            .then((response) => {
                if (response.status === 200) {
                    return response.json();
                } else {
                    return Promise.reject(`Unexpected Status Code: ${response.status}`);
                }
            })
            .then(data =>
                // Set form state with the existing data
                setLibraries(data)
            )
            .catch(console.log);
        //gets the user's ID or email
        let userEmail = null;
        if (token) {
            const decoded = jwtDecode(token);
            userEmail = decoded.sub || decoded.userId || decoded.id;
            fetch(`http://localhost:8080/api/user/${userEmail}`, getInit)
            .then(response => response.text())
            .then(data => {setAppUserId(data);});
        } else {
            navigate("/login");
        }
    }, [])
    
    // Searching for a book
    const searchBook = (event) => {
        event.preventDefault();
        if(!searchTerm){
            return;
        }
        fetch(`http://localhost:8080/api/book/search?q=intitle:${searchTerm}`, getInit)
            .then(response => 
                // Get the response
                response.json()
            )
            .then(data => {
                // Process our data
                //console.log(data)
                setBooks(data.filter((book)=>book.isbn));
            })
            .catch(console.log)
        
    }

    //triggered when user presses delete button, begins the donation process
    const handleDonatedBook = (book) => {
        if(libraryId === ""){
            setErrors(["Must select a valid library"]);
            return;
        }
        else{
            //console.log(libraryId);
            fetch(`http://localhost:8080/api/book/${book.isbn}`, getInit)
            .then((response) => {
                //if book already exists, just donate another copy
                if(response.status === 200){
                    return response.json();
                }
                else if(response.status === 404){
                    addBook(book);
                    return null;
                }
                else{
                    return Promise.reject(`Unexpected Status Code of ${response.status}`);
                }
            })
            .then((data)=>{
                if(data){
                    addLibraryBook(data)
                }
            })
        }
    }
    
    //adds a book to the database
    const addBook = (book) =>{
         const init = {
            method: "POST",
            headers:{
                "Content-Type":"application/json",
                Authorization:`Bearer ${token}}`
            },
            body: JSON.stringify(book)
        };
        fetch("http://localhost:8080/api/book/", init)
        .then(response=>{
            if(response.status === 201 || response.status === 400){
                return response.json();
            }
            else{
                return Promise.reject(`Unexpected Status Code of ${response.status}`);
            }
        })
        .then((data) => {
            if(data.isbn){
                addLibraryBook(data);
            }
            else{
                setErrors(data);
            }
        });
    }

    //adds library book to the database
    const addLibraryBook = (book) =>{
        const today = new Date();
        const year = today.getFullYear();
        const month = String(today.getMonth() + 1).padStart(2, '0');
        const day = String(today.getDate()).padStart(2, '0');
        const addedOn = `${year}-${month}-${day}`;
        const libraryBook = {
            book,
            library: {
                libraryId
            },
            status: "AVAILABLE",
            addedOn
        }
        const init = {
            method: "POST",
            headers:{
                "Content-Type":"application/json",
                Authorization:`Bearer ${token}}`
            },
            body: JSON.stringify(libraryBook)
        };
        fetch("http://localhost:8080/api/library-book/", init)
        .then(response=>{
            if(response.status === 201){
                handleDonation(book);
                return [];
            }
            else if(response.status === 400){
                return response.json();
            }
            else{
                return Promise.reject(`Unexpected Status Code of ${response.status}`);
            }
        })
        .then((data) => {
            setErrors(data);
        });
    }
    //adds a donation 
    const handleDonation = (book) =>{
        const isbn = book.isbn;
        //console.log(isbn);
        //date adjustment from default date time zone
        const today = new Date();
        const year = today.getFullYear();
        const month = String(today.getMonth() + 1).padStart(2, '0');
        const day = String(today.getDate()).padStart(2, '0');
        const donationDate = `${year}-${month}-${day}`; // e.g., 2025-07-23
        const donation = {
            isbn,
            libraryId,
            libraryBook:{book:{isbn}},
            donationDate,
            appUserId 
        }
        //console.log(donation);
        const init = {
            method: "POST",
            headers:{
                "Content-Type":"application/json",
                Authorization:`Bearer ${token}}`
            },
            body: JSON.stringify(donation)
        };
        fetch(url, init)
        .then(response=>{if(response.status === 201){
                window.alert(book.title + " successfully donated.");
                return [];
            }
            else if(response.status === 400){
                return response.json();
            }
            else{
                return Promise.reject(`Unexpected Status Code of ${response.status}`);
            }
        })
        .then((data) => {
            setErrors(data);
        });
    };

    return (
        <>
            <header id="donate"/>
            <section className="donate-container">
                <div className="line"></div>
                <h2>Donate a Book</h2>
                {errors.length > 0 &&
                <div id = "errors" className="alert alert-danger">
                    <h3>Errors: </h3>
                    <ul>
                        {errors.map((error)=>(<li key = {error}>{error}</li>))}
                    </ul>
                </div>
                }
                <form>
                    <fieldset className="form-group">
                        <label htmlFor="library">Libraries</label>
                        <select
                        id="library"
                        name="library"
                        onChange={(event)=>{setLibraryId(event.target.value);}}
                        >
                        <option value = "">Select a Library</option>
                        {
                            libraries.map((library)=>(
                            <option key={library.libraryId} value={library.libraryId}>{library.name}</option>
                            ))
                        }
                        </select>
                    </fieldset>
                </form>
                <div className="search-area">
                    <form onSubmit={searchBook}>
                        <input
                            id="searchTerm"
                            name="searchTerm" 
                            type="text"
                            onChange={handleChange}
                        >
                        </input>
                        <button 
                            type="submit"
                            className="btn btn-dark"
                        >
                            Search
                        </button>
                    </form>
                </div>
                {books.length !== 0 && 
                <table className="table table-striped table-bordered">
                    <thead>
                        <tr>
                            <th>Title</th>
                            <th>Author</th>
                            <th>Publication Year</th>
                            <th>Publisher</th>
                            <th>&nbsp;</th>
                        </tr>
                    </thead>
                    <tbody>
                        {books.map((book)=>(
                            <tr key={crypto.randomUUID()}>
                                <td>{book.title}</td>
                                <td>{book.author}</td>
                                <td>{book.publicationYear}</td>
                                <td>{book.publisher}</td>
                                <td>{<button className="btn btn-outline-primary mr-2"
                                onClick={()=>handleDonatedBook(book)}>Donate</button>}
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
                }
            </section>
            
            <div>&nbsp;</div>
            <div>&nbsp;</div>
            <div>&nbsp;</div>
            <div>&nbsp;</div>

            <div class="footer">
                <div className="text-center p-3">
                    © 2025 Copyright - Books Incorporated
                    <nav>
                        <Link className="aboutFooter" to={'/about-us'}>About Us</Link>
                    </nav>
                </div>
            </div>
        </>
    )
}

export default DonateBook;