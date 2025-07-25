import { useState, useEffect} from 'react';
import axios from 'axios';
import "./css/BookSearch.css";
import { Link } from 'react-router-dom';

const BookSearch = () => {
    const [query, setQuery] = useState('');
    const [books, setBooks] = useState([]);
    const [libraries, setLibraries] = useState([]);
    const [error, setError] = useState(null);
    const [loading, setLoading] = useState(false);
    const [selectedLibraryId, setSelectedLibraryId] = useState("");

    const API_KEY = process.env.REACT_APP_GOOGLE_BOOKS_API_KEY;

    // Check if user is an admin
    const roles = JSON.parse(localStorage.getItem('roles') || '[]');
    const isAdmin = roles.includes('ROLE_ADMIN');

    useEffect(() =>{
            //gets the libraries for the select input
            fetch("http://localhost:8080/api/library", {headers:{
                Authorization: `Bearer ${localStorage.getItem("jwt_token")}`}})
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
        }, [])

    const handleSearch = async (event) => {
        event.preventDefault();
        setError(null);
        setLoading(true);
        setBooks([]);

        try {
            const response = await axios.get(
                `https://www.googleapis.com/books/v1/volumes?q=${encodeURIComponent(query)}&key=${API_KEY}`
            );

            if (response.data.items) {
                setBooks(response.data.items);
            } else {
                setError('No books found for this query.');
            }
        } catch (err) {
            setError('Failed to fetch books. Please try again.');
            console.error(err);
        } finally {
            setLoading(false);
        }
    };
    
    const addToLibrary = async (book) => {
        const confirmAdd = window.confirm(
            `Are you sure you want to add "${book.volumeInfo.title || 'this book'}" to the library?`
        );
        if (!confirmAdd) {
            return;
        }

        try {
            const jwtToken = localStorage.getItem('jwt_token');
            if (!jwtToken) {
                setError('Please log in as an admin to add books.');
                return;
            }

            if (!isAdmin) {
                setError('Only admins can add books to the library.');
                return;
            }

            // Get today's date in YYYY-MM-DD format
            const today = new Date();
            const year = today.getFullYear();
            const month = String(today.getMonth() + 1).padStart(2, '0');
            const day = String(today.getDate()).padStart(2, '0');
            const addedOn = `${year}-${month}-${day}`; // e.g., 2025-07-23

            // Create the book payload
            const bookPayload = {
                title: book.volumeInfo.title || 'Unknown Title',
                isbn: book.volumeInfo.industryIdentifiers?.find(id => id.type === 'ISBN_13')?.identifier ||
                      book.volumeInfo.industryIdentifiers?.find(id => id.type === 'ISBN_10')?.identifier || '',
                author: book.volumeInfo.authors?.join(', ') || 'Unknown Author',
                publisher: book.volumeInfo.publisher || null,
                publicationYear: parseInt(book.volumeInfo.publishedDate?.substring(0, 4)) || 0,
                genre: book.volumeInfo.categories?.[0] || null,
                description: book.volumeInfo.description || null,
                libraryBooks: null
            };

            console.log('Adding book payload:', JSON.stringify(bookPayload, null, 2)); // Debug book payload

            // Check if book exists by ISBN or add new book
            let bookId = bookPayload.bookId;
            try {
                const checkResponse = await axios.get(
                    `http://localhost:8080/api/book/isbn/${bookPayload.isbn}`,
                    {
                        headers: {
                            Authorization: `Bearer ${jwtToken}`
                        }
                    }
                );
                if (checkResponse.data) {
                    bookId = checkResponse.data.bookId; // Reuse existing book
                    console.log('Book found with ID:', bookId);
                }
            } catch (err) {
                if (err.response?.status !== 404) {
                    throw err; // Rethrow non-404 errors
                }
                // Book not found, create new book
                const bookResponse = await axios.post(
                    'http://localhost:8080/api/book',
                    bookPayload,
                    {
                        headers: {
                            Authorization: `Bearer ${jwtToken}`
                        }
                    }
                );
                bookId = bookResponse.data.bookId;
                console.log('Book created with ID:', bookId);
            }

            // Add to library_books
            const libraryBookPayload = {
                library: {
                    libraryId: selectedLibraryId
                },
                book: {
                    bookId: bookId
                },
                status: 'AVAILABLE',
                addedOn: addedOn
            };

            console.log('Adding library book payload:', JSON.stringify(libraryBookPayload, null, 2)); // Debug library book payload

            const response = await axios.post(
                'http://localhost:8080/api/library-book',
                libraryBookPayload,
                {
                    headers: {
                        Authorization: `Bearer ${jwtToken}`
                    }
                }
            );
            console.log('Response:', response.data); // Debug response
            alert('Book added to library!');
        } catch (err) {
            console.error('Add to library error:', err.response?.data || err);
            setError(err.response?.data?.message || err.response?.data?.[0] || 'Failed to add book to library. Please check server logs.');
        }
    };

    return (
        <div>
            <h2 className='book-search-header'>Book Search</h2>
            <form className='book-search-form' onSubmit={handleSearch}>
                {//Users don't need to see the library selection dropdown since they can't add books here
                localStorage.getItem("roles") && localStorage.getItem("roles").includes("ROLE_ADMIN") &&
                    <fieldset className="form-group">
                        <label htmlFor="library">Libraries</label>
                        <select
                            id="library"
                            name="library"
                            onChange={(event)=>{setSelectedLibraryId(event.target.value);}}
                            >
                            <option value = "">Select a Library</option>
                            {
                                libraries.map((library)=>(
                                <option key={library.libraryId} value={library.libraryId}>{library.name}</option>
                                ))
                            }
                        </select>
                    </fieldset>
                }
                <input
                    type="text"
                    value={query}
                    onChange={(e) => setQuery(e.target.value)}
                    placeholder="Enter search term (e.g., title, author)"
                />
                <button type="submit" disabled={loading}>
                    {loading ? 'Searching...' : 'Search'}
                </button>
            </form>
            {error && <p>{error}</p>}
            {books.length > 0 && (
                <table className="table table-striped mt-4">
                    <thead className="thead-dark">
                        <tr>
                            <th>Title</th>
                            <th>Authors</th>
                            <th>Published Date</th>
                            <th>Cover Image</th>
                            {isAdmin && <th>Action</th>}
                        </tr>
                    </thead>
                    <tbody>
                        {books.map((book) => (
                            <tr key={book.id}>
                                <td>{book.volumeInfo.title || 'No title available'}</td>
                                <td>{book.volumeInfo.authors?.join(', ') || 'Unknown'}</td>
                                <td>{book.volumeInfo.publishedDate || 'Unknown'}</td>
                                <td>
                                    {book.volumeInfo.imageLinks?.thumbnail ? (
                                        <img
                                            src={book.volumeInfo.imageLinks.thumbnail}
                                            alt={`Cover for ${book.volumeInfo.title}`}
                                        />
                                    ) : (
                                        'No image available'
                                    )}
                                </td>
                                {isAdmin && (
                                    <td>
                                        <button onClick={() => addToLibrary(book)}>
                                            Add to Library
                                        </button>
                                    </td>
                                )}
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
};

export default BookSearch;