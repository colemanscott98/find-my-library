import { useState } from "react";
import request from "superagent";

const BOOK_DEFAULT = {
    isbn: "",
    title: "",
    author: "",
    publisher: "",
    publication_year: 0,
    genre: ""
}

function DonateBook() {
    // State Variables
    const [book, setBook] = useState(BOOK_DEFAULT);
    const [errors, setErrors] = useState([]);
    const url = "http://localhost:8080/api/donation"
    const apiKey = process.env.API_KEY;
    
    // Method for handling changes to the search area form field
    const handleChange = (event) => {
        const newBook = {...book};

        newBook[event.target.name] = event.target.value;
        console.log(newBook);
        // Update states with the modified copy
        setBook(newBook);
    }
    
    // Searching for a book
    const searchBook = (event) => {
        event.preventDefault();

        fetch(`${url}?q=intitle:${book.searchTerm}&key=${apiKey}`)
            .then(response => 
                // Get the response
                response.json()
            )
            .then(data => {
                // Process our data
                console.log(data)
            })
            .catch(console.error)
        
    }

    return (
        <>
            <header id="donate"/>
            <section>
                <div className="line"></div>
                <h2>Donate a Book</h2>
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
                            className="bnt btn-dark"
                        >
                            Search
                        </button>
                    </form>
                </div>
            </section>
        </>
    )
}

export default DonateBook;