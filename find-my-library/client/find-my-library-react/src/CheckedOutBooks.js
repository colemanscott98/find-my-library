import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { jwtDecode } from "jwt-decode";

function CheckedOutBooks() {
    const [checkedBooks, setCheckedBooks] = useState([]);
    const [libraryBooks, setLibraryBooks] = useState([]);
    const [libraries, setLibraries] = useState([]);
    const [books, setBooks] = useState([]);
    const [error, setError] = useState(null);
    const navigate = useNavigate();

    const roles = JSON.parse(localStorage.getItem("roles") || "[]");


    // Get userId from JWT token
    const token = localStorage.getItem("jwt_token");
    let userId = null;
    if (token) {
        const decoded = jwtDecode(token);
        userId = decoded.sub || decoded.userId || decoded.id;
    } else {
        setError("Please log in to view checked-out books.");
        navigate("/login");
    }

    const urlCheck = `http://localhost:8080/api/checkout/user/${userId}`;
    const urlLibraryBook = "http://localhost:8080/api/library-book";
    const urlLibrary = "http://localhost:8080/api/library";
    const urlBook = "http://localhost:8080/api/book";

    // Setting four different datasets
    useEffect(() => {
        if (!userId) return;

        const headers = {
            Authorization: `Bearer ${token}`,
            "Content-Type": "application/json",
        };

        fetch(urlCheck, { headers })
            .then((response) => {
                if (response.status === 200) { // Request has succeeded 
                    return response.json();
                } else if (response.status === 401) {
                    setError("Unauthorized. Please log in again.");
                    navigate("/login");
                    return Promise.reject("Unauthorized")
                } else { // Request has failed
                    return Promise.reject(`Unexpected Status Code: ${response.status}`);
                }
            })
            .then(data =>
                // Set form state with the existing state data
                setCheckedBooks(data)
            )
            .catch(console.log);

        fetch(urlLibraryBook, { headers })
            .then((response) => {
                if (response.status === 200) { // Request has succeeded 
                    return response.json();
                } else { // Request has failed
                    return Promise.reject(`Unexpected Status Code: ${response.status}`);
                }
            })
            .then(data =>
                // Set form state with the existing state data
                setLibraryBooks(data)
            )
            .catch(console.log);

        fetch(urlLibrary, { headers })
            .then((response) => {
                if (response.status === 200) { // Request has succeeded 
                    return response.json();
                } else { // Request has failed
                    return Promise.reject(`Unexpected Status Code: ${response.status}`);
                }
            })
            .then(data =>
                // Set form state with the existing state data
                setLibraries(data)
            )
            .catch(console.log);

        fetch(urlBook, { headers })
            .then((response) => {
                if (response.status === 200) { // Request has succeeded 
                    return response.json();
                } else { // Request has failed
                    return Promise.reject(`Unexpected Status Code: ${response.status}`);
                }
            })
            .then(data =>
                // Set form state with the existing state data
                setBooks(data)
            )
            .catch(console.log);
    }, [userId, token])

    // 'Delete' Method
    const returnCheckedOutBook = (checkoutId) => {
        const checkOut = checkedBooks.find(cb => cb.checkout_id === checkoutId);
        const libraryBook = libraryBooks.find(lb => lb.library_book_id === checkOut.library_book_id);
        const library = libraries.find(l => l.library_id === libraryBook.library_id);
        const book = books.find(b => b.book_id === libraryBook.book_id);

        if (window.confirm(
            `Return book: ${book.title} by ${book.author}, checked out on ${checkOut.checkout_date}, to ${library.name}?`)) {

            const init = {
                method: 'DELETE'
            }

            fetch(`${urlCheck}/${checkOut}`, init)
                .then(response => {
                    if (response.status === 204) {
                        // Create a copy of the array
                        // Remove the check out from our dataset
                        const newCheckouts = checkedBooks.filter(cb => cb.checkout_id !== checkoutId);

                        // Update the check out state
                        setCheckedBooks(newCheckouts);
                    } else {
                        return Promise.reject(`Unexpected Status Code: ${response.status}`);
                    }
                })
                .catch(console.log)
        }
    }

    const createRow = (element) => {
        const libraryBook = libraryBooks.find(lb => lb.library_book_id === element.library_book_id);
        const library = libraries.find(l => l.library_id === libraryBook.library_id);
        const book = books.find(b => b.book_id === libraryBook.book_id);

        return `<tr key=${element.checkout_id}>
                    <td>${book.title}</td>
                    <td>${book.author}</td>
                    <td>${book.isbn}</td>
                    <td>${library.name}</td>
                    <td>${element.checkout_date}</td>
                    <td>
                        <button 
                            className="btn btn-danger mr-4" 
                            onClick={() => returnCheckedOutBook(${element.checkout_id})}
                        >
                            Return
                        </button>
                    </td>
                </tr>`
    }

    return (
        <>
            <section>
                <div className="line"></div>
                <h2>Checked Out Books</h2>
                <button
                    className="btn btn-success mb-4 ml-2"
                    onClick={() => {
                        if (roles.includes("ROLE_ADMIN")) {
                            navigate("/account/admin");
                        } else if (roles.includes("ROLE_USER")) {
                            navigate("/account/user");
                        } else {
                            navigate("/login");
                        }
                    }}
                >
                    Return
                </button>
                <table className="table table-striped table-dark">
                    <thead className="thead-dark">
                        <tr>
                            <th>Title</th>
                            <th>Author</th>
                            <th>ISBN</th>
                            <th>Library</th>
                            <th>Checked Out Date</th>
                            <th>&nbsp;</th>
                        </tr>
                    </thead>
                    <tbody>
                        {checkedBooks.filter(cb => cb.app_user_id === userId).map((book) => (
                            createRow(book)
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

export default CheckedOutBooks;