import { useState, useEffect } from 'react';
import axios from 'axios';
import {jwtDecode} from 'jwt-decode';
import { Link, useNavigate } from 'react-router-dom';

function Checkout() {
    const [books, setBooks] = useState([]);
    const [error, setError] = useState(null);
    const navigate = useNavigate();
    const roles = JSON.parse(localStorage.getItem("roles") || "[]");

    useEffect(() => {
        const fetchBooks = async () => {
            try {
                const token = localStorage.getItem('jwt_token');

                const response = await axios.get('http://localhost:8080/api/book', {
                    headers: {
                        Authorization: `Bearer ${token}`, 
                    },
                });

                setBooks(response.data); 
            } catch (err) {
                setError('Failed to fetch books. Please try again later.');
                console.error(err);
            }
        };

        fetchBooks();
    }, []); 

    const handleCheckout = async (bookId) => {
        try {
            const token = localStorage.getItem('jwt_token');
            if (!token) {
                setError('User not authenticated. Please log in.');
                return;
            }

            const decoded = jwtDecode(token);
            const appUserId = decoded.sub; 
            if (!appUserId) {
                setError('User ID not found in token. Please log in again.');
                return;
            }
            const book = books.find((b) => b.bookId === bookId);
            if (!book || !book.libraryBooks || book.libraryBooks.length === 0) {
                setError('No library book available for checkout.');
                return;
            }

            const libraryBook = book.libraryBooks[0]; 
            if (libraryBook.status !== 'AVAILABLE') {
                setError('This book is not available for checkout.');
                return;
            }

            const checkoutData = {
                appUserId: appUserId,
                libraryBook: {
                    libraryBookId: libraryBook.libraryBookId,
                    library: libraryBook.library,
                    book: { bookId: book.bookId }, // Minimal book data
                    status: libraryBook.status,
                    addedOn: libraryBook.addedOn,
                },
                checkoutDate: new Date().toISOString().split('T')[0], // Current date in YYYY-MM-DD
            };

            const response = await axios.post('http://localhost:8080/api/checkout', checkoutData, {
                headers: {
                    Authorization: `Bearer ${token}`,
                },
            });

            if (response.status === 201) {
                alert(`Book "${book.title}" checked out successfully!`);
                // Refresh the book list to reflect updated availability
                const updatedBooks = await axios.get('http://localhost:8080/api/book', {
                    headers: { Authorization: `Bearer ${token}` },
                });
                setBooks(updatedBooks.data);
            }
        } catch (err) {
            setError('Failed to check out book. Please try again.');
            console.error(err);
        }
    };

    if (error) {
        return <div>{error}</div>;
    }

    return (
        <div>
            <h2>Available Books</h2>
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
            {books.length === 0 ? (
                <p>No books available.</p>
            ) : (
                <table style={{ width: '100%', borderCollapse: 'collapse' }}>
                    <thead>
                        <tr style={{ backgroundColor: '#f2f2f2' }}>
                            <th style={{ border: '1px solid #ddd', padding: '8px' }}>Title</th>
                            <th style={{ border: '1px solid #ddd', padding: '8px' }}>Author</th>
                            <th style={{ border: '1px solid #ddd', padding: '8px' }}>ISBN</th>
                            <th style={{ border: '1px solid #ddd', padding: '8px' }}>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        {books.map((book) => (
                            <tr key={book.bookId}>
                                <td style={{ border: '1px solid #ddd', padding: '8px' }}>{book.title}</td>
                                <td style={{ border: '1px solid #ddd', padding: '8px' }}>{book.author}</td>
                                <td style={ { border: '1px solid #ddd', padding: '8px' }}>{book.isbn}</td>
                                <td style={{ border: '1px solid #ddd', padding: '8px' }}>
                                    <button
                                        onClick={() => handleCheckout(book.bookId)}>
                                        Checkout
                                    </button>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            )}
            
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
        </div>
    );
}

// Placeholder for checkout functionality
const handleCheckout = (bookId) => {
    // Implement checkout logic here (e.g., call an API to mark the book as checked out)
    alert(`Checking out book with ID: ${bookId}`);
};

export default Checkout;