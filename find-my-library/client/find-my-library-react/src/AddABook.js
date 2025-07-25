import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";

const BOOK_DEFAULT = {
    isbn: "",
    title: "",
    author: "",
    publisher: "",
    publication_year: 0,
    genre: ""
}

function AddBook() {
    // State Variables
    const [book, setBook] = useState(BOOK_DEFAULT);
    const [errors, setErrors] = useState([]);

    const url = "http://localhost:8080/api/book";
    const navigate = useNavigate();

    useEffect(() => {
        setBook(BOOK_DEFAULT);
    }, [])

    const handleSubmit = (event) => {
        event.preventDefault();
        addNewBook();
    }

    // Change handler method for form fields
    const handleChange = (event) => {
        // Create a copy of the current state
        const newBook = {...book};

        newBook[event.target.name] = event.target.value;

        // Update states with the modified copy
        setBook(newBook);
    }

    // CRUD function
    const addNewBook = () => {
        const init = {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Bearer ${localStorage.getItem("jwt_token")}`
            },
            body: JSON.stringify(book)
        }

        fetch(url, init)
            .then(response => {
                if (response.status === 201 || response.status === 400) {
                    // 201 = successfully created new book
                    // 400 = validation error
                    return response.json();
                } else {
                    // Unexpected error
                    return Promise.reject(`Unexpected Status Code: ${response.status}`);
                }
            })
            .then(data => {
                if (data.bookId) { // Happy Path
                    navigate('/account/admin/manage/books')
                } else { // Unhappy Path
                    setErrors(data);
                }
            })
            .catch(console.log)
    }

    return (
        <>
            <header id="addBook"/>
            <section className="container">
                <div className="line"></div>
                <h2 className="mb-4">
                    Add a Book
                </h2>
                    {errors.length > 0 && (
                        <div className="alert alert-danger">
                            <p>The following errors were found:</p>
                            <ul>
                                {errors.map((error) => (
                                    <li key={error}>{error}</li>
                                ))}
                            </ul>
                        </div>
                    )}
                    <form onSubmit={handleSubmit}>
                        <fieldset className="form-group">
                            <label htmlFor="isbn">ISBN</label>
                            <input
                                id="isbn"
                                name="isbn"
                                type="text"
                                className="form-control"
                                value={book.isbn}
                                onChange={handleChange}
                            >
                            </input>
                        </fieldset>
                        <fieldset className="form-group">
                            <label htmlFor="title">Title</label>
                            <input
                                id="title"
                                name="title"
                                type="text"
                                className="form-control"
                                value={book.title}
                                onChange={handleChange}
                            >
                            </input>
                        </fieldset>
                        <fieldset className="form-group">
                            <label htmlFor="author">Author</label>
                            <input
                                id="author"
                                name="author"
                                type="text"
                                className="form-control"
                                value={book.author}
                                onChange={handleChange}
                            >
                            </input>
                        </fieldset>
                        <fieldset className="form-group">
                            <label htmlFor="publisher">Publisher</label>
                            <input
                                id="publisher"
                                name="publisher"
                                type="text"
                                className="form-control"
                                value={book.publisher}
                                onChange={handleChange}
                            >
                            </input>
                        </fieldset>
                        <fieldset className="form-group">
                            <label htmlFor="publication_year">Publication Year</label>
                            <input
                                id="publication_year"
                                name="publication_year"
                                type="text"
                                className="form-control"
                                value={book.publication_year}
                                onChange={handleChange}
                            >
                            </input>
                        </fieldset>
                        <fieldset className="form-group">
                            <label htmlFor="genre">Genre</label>
                            <input
                                id="genre"
                                name="genre"
                                type="text"
                                className="form-control"
                                value={book.genre}
                                onChange={handleChange}
                            >
                            </input>
                        </fieldset>
                        <div className="mt-4 ml-2">
                            <button
                                type="submit"
                                className="btn btn-success mt-4 mr-4"
                            >
                                Add Book
                            </button>
                            <Link
                                type="button"
                                to={'/account/admin/manage/books'}
                                className="btn btn-danger mt-4"
                            >
                                Cancel
                            </Link>
                        </div>
                    </form>
            </section>
        </>
    )
}

export default AddBook;