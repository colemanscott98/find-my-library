import { useState, useEffect} from "react";
import { useNavigate } from "react-router-dom";
import { jwtDecode } from "jwt-decode";

function DonateBook() {
    // State Variables
    const [searchTerm, setSearchTerm] = useState("");
    const [books, setBooks] = useState([]);
    const [libraries, setLibraries] = useState([]);
    const [libraryId, setLibraryID] = useState("");
    const [errors, setErrors] = useState("");
    const url = "http://localhost:8080/api/donation"
    const apiKey = process.env.API_KEY;
    const navigate = useNavigate();

    const userId = localStorage.getItem("userId");
    const token = localStorage.getItem("jwt_token");
    let userEmail = null;
    if (token) {
        const decoded = jwtDecode(token);
        userEmail = decoded.sub || decoded.userId || decoded.id;
    } else {
        navigate("/login");
    }
    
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
            .catch(console.log)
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
                setBooks(data)
            })
            .catch(console.error)
        
    }
    
    //adds a donation 
    const handleDonation = (isbn) =>{
        let yourDate = new Date();
        const dateString = yourDate.toISOString().split('T')[0]
        const donation = {
            isbn,
            libraryId,
            libraryBook:{book:{isbn}},
            donationDate: dateString,
            userId 
        }
        console.log(donation);
        const init = {
            method: "POST",
            headers:{
                "Content-Type":"application/json",
                Authorization:`Bearer ${token}}`
            },
            body: JSON.stringify(donation)
        };
        fetch(url, init)
        .then(response=>{
            console.log(response.json());
        });
    }

    return (
        <>
            <header id="donate"/>
            <section>
                <div className="line"></div>
                <h2>Donate a Book</h2>
                <form>
                        <fieldset className="form-group">
                        <label htmlFor="library">Libraries</label>
                        <select
                        id="library"
                        name="library"
                        value={""}
                        onChange={(event)=>{setLibraryID(event.target.value); console.log(libraryId)}}
                        >
                        <option selected value = "">Select a Library</option>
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
                {books.length != 0 && 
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
                                onClick={()=>handleDonation(book.isbn)}>Donate</button>}
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
                }
            </section>
        </>
    )
}

export default DonateBook;