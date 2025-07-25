import { useEffect, useState } from "react";
import { Link } from "react-router-dom";

function BooksList() {
    const [books, setBooks] = useState([]);
    //const url = 'https://localhost:8080/api//account/admin/manage/books'
    const url = "http://localhost:8080/api/book";
    const authorizationHeaders = 
    {
        Authorization: `Bearer ${localStorage.getItem("jwt_token")}`
    };

    // useEffect to fetch data when components mount
    useEffect(() => {
        fetch(url, {headers: authorizationHeaders})
            .then((response) => {
                if (response.status === 200) {
                    return response.json();
                } else {
                    return Promise.reject(`Unexpected Status Code: ${response.status}`);
                }
            })
            .then(data =>
                // Set form state with the existing data
                setBooks(data)
            )
            .catch(console.log)
    }, [])

    // Handle Delete
    const handleDeleteBook = (book) => {
        
        if (window.confirm (
            `Delete book: ${book.title} ${book.publicationYear} by ${book.author}`)) {
                const init = {
                    method: 'DELETE',
                    headers: authorizationHeaders
                }

            fetch(`${url}/${book.bookId}`, init) 
                .then(response => {
                    if (response.status === 204) {
                        // Create a copy of the array
                        // Remove the book from our library
                        const newBooks = books.filter(b => b.bookId !== book.bookId);

                        // Update the book state
                        setBooks(newBooks);
                    } else {
                        return Promise.reject(`Unexpected Status Code: ${response.status}`);
                    } 
                })
                .catch(console.log)
        }
    }

    return (
        <>
            <section>
                <div className="line"></div>
                <h2 className="mb-4">Books</h2>
                <Link 
                    className="btn btn-success mb-4 ml-2"
                    to={'/account/admin/manage/books/add'}
                >
                    Add a Book
                </Link>
                <Link
                    className="btn btn-warning mb-4 ml-2"
                    to={'/account/admin/manage'}
                >
                    Return 
                </Link>
                <table className="table table-striped">
                    <thead className="thead-dark">
                        <tr>
                            <th>ISBN</th>
                            <th>Title</th>
                            <th>Author</th>
                            <th>Publisher</th>
                            <th>Publication Year</th>
                            <th>Genre</th>
                            <th>&nbsp;</th>
                        </tr>
                    </thead>
                    <tbody>
                    {books.map((book) => (
                        <tr key={book.bookId}>
                            <td>{book.isbn}</td>
                            <td>{book.title}</td>
                            <td>{book.author}</td>
                            <td>{book.publisher}</td>
                            <td>{book.publicationYear}</td>
                            <td>{book.genre}</td>
                            <td>
                                <button
                                    className="btn btn-danger mr-4 ml-2"
                                    onClick={() => handleDeleteBook(book)}
                                >
                                    Delete
                                </button>
                            </td>
                        </tr>
                    ))}
                </tbody>
                </table>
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

export default BooksList;