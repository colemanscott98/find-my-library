import { useEffect, useState } from "react";
import { Link,  useParams } from "react-router-dom";
import { jwtDecode } from "jwt-decode";

function LibraryBooksList() {
    const [books, setBooks] = useState([]);
    const [libraryBooks, setLibraryBooks] = useState([]);
    const [checkout, setCheckout] = useState([])
    const {libraryId} = useParams();
    //const url = 'https://localhost:8080/api//account/admin/manage/books'
    const url = `http://localhost:8080/api/library-book/library/${libraryId}`
    const basicUrl = "http://localhost:8080/api/library-book/"
    //const token = "eyJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJmaW5kLW15LWxpYnJhcnkiLCJzdWIiOiJ1c2VyQG1haWwuY29tIiwiYXV0aG9yaXRpZXMiOiJST0xFX1VTRVIiLCJleHAiOjE3NTMzOTk3MTh9.IBDTpvXMp1YS25bpY0z3nIdH6INm0YMfrrnjD3klRQ4";
    const token = localStorage.getItem("jwt_token");
    const userId = "6aaba677-485c-4dc5-9ec2-4194b3c2df2b";
    if (token) {
        const decoded = jwtDecode(token);
    } else {
        // setError("Please log in to view checked-out books.");
        // navigate("/login");
    }
    useEffect(() => {
            const fetchLibraryBookList = async () => {
                fetch(url, {
                    headers: {
                        Authorization: `Bearer ${token}`
                    }
                })
                .then((response) => {
                    if (response.status === 200) { // Request has succeeded 
                        return response.json();
                    } else { // Request has failed
                        return Promise.reject(`Unexpected Status Code: ${response.status}`);
                    }
                })
                .then(data => {
                    console.log(data);
                    // Set form state with the existing state data
                    setLibraryBooks(data)
                    }
                )
                .catch(console.log)
            }
            fetchLibraryBookList();
        }, [])

    useEffect(() => {
        if (libraryBooks.length > 0) {
            const fetchBooks = async () => {
                const bookPromises = libraryBooks.map((libraryBook) =>
                    fetch(`http://localhost:8080/api/book/${libraryBook.book.isbn}`, {
                        headers: {
                            Authorization: `Bearer ${token}`
                        }
                    })
                    .then((response) => {
                        if (response.status === 200) {
                            return response.json();
                        } else {
                            return Promise.reject(`Unexpected Status Code: ${response.status}`);
                        }
                    })
                )

                Promise.all(bookPromises)
                    .then(bookDataArray => {
                        setBooks(bookDataArray);
                    })
                    .catch(console.log);
            };
            fetchBooks();
        }
    }, [libraryBooks]); 

    // Handle Delete
    const handleCheckoutBook = (bookId) => {
        const libraryBook = libraryBooks.find(lb => lb.book.isbn === bookId);
        if (window.confirm (`Checkout book?`)) {
                const init = {
                    method: 'DELETE',
                    headers: {
                     Authorization: `Bearer ${token}`
                    }
                }
            /*Checkout portion removed due to scope and implementation issues
            fetch(`http://localhost:8080/api/checkout`, {
                method: 'POST',
                headers: {
                    Authorization: `Bearer ${token}`,
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({ 
                    appUserId: userId,
                    libraryBook: libraryBook,
                    checkoutDate: new Date().toISOString().split('T')[0]
                })
            })
            .then(response => {
                if(response.status === 200) {
                    return response.json();
                } else {
                    return Promise.reject(`Unexpected Status Code: ${response.status}`);
                }
            })
            .catch(console.log);*/

            fetch(`${basicUrl}${libraryBook.libraryBookId}`, init) 
                .then(response => {
                    if (response.status === 204) {
                        // Create a copy of the array
                        // Remove the book from our library
                        const newBooks = books.filter(b => b.bookId !== bookId);

                        // Update the book state
                        setBooks(newBooks);
                        window.location.reload();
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
                {localStorage.getItem("roles") && localStorage.getItem("roles").includes("ROLE_ADMIN") &&
                <Link 
                    className="btn btn-success mb-4 ml-2"
                    to={`/account/admin/manage/books/add/${libraryId}`}
                >
                    Add a Book
                </Link>
                }
                <table className="table table-striped table-dark">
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
                        //UUID is to ensure each book has a unique key; it's not actually used outside of this
                        <tr key={crypto.randomUUID()}>
                            <td>{book.isbn}</td>
                            <td>{book.title}</td>
                            <td>{book.author}</td>
                            <td>{book.publisher}</td>
                            <td>{book.publicationYear}</td>
                            <td>{book.genre}</td>
                            <td>
                                <Link
                                    className="btn btn-danger mr-4 ml-2"
                                    onClick={() => handleCheckoutBook(book.isbn)}
                                >
                                    Check Out
                                </Link>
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

export default LibraryBooksList;