import React, { useState } from 'react';
import axios from 'axios';

const BookSearch = () => {
    const [query, setQuery] = useState('');
    const [books, setBooks] = useState([]);
    const [error, setError] = useState(null);
    const [loading, setLoading] = useState(false);

    const API_KEY = process.env.REACT_APP_GOOGLE_BOOKS_API_KEY; 

    // Check if user is an admin
    const roles = JSON.parse(localStorage.getItem('roles') || '[]');
    const isAdmin = roles.includes('ROLE_ADMIN');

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

            await axios.post(
                'http://localhost:8080/api/library-book',
                {
                    library: {
                        libraryId: '1e4b2efc-e321-44e9-9687-478aab1c6840' // Ideally would like to choose a library to add to.
                    },
                    book: {
                        bookId: crypto.randomUUID(),
                        title: book.volumeInfo.title || 'Unknown Title',
                        isbn: book.volumeInfo.industryIdentifiers?.find(id => id.type === 'ISBN_13')?.identifier || 
                              book.volumeInfo.industryIdentifiers?.find(id => id.type === 'ISBN_10')?.identifier || '',
                        author: book.volumeInfo.authors?.join(', ') || 'Unknown Author',
                        publisher: book.volumeInfo.publisher || '',
                        publicationYear: book.volumeInfo.publishedDate?.substring(0, 4) || '',
                        genre: book.volumeInfo.categories?.[0] || '',
                        description: book.volumeInfo.description || ''
                    },
                    status: 'AVAILABLE',
                    addedOn: new Date().toISOString().split('T')[0]
                },
                {
                    headers: {
                        Authorization: `Bearer ${jwtToken}`
                    }
                }
            );
            alert('Book added to library!');
        } catch (err) {
            console.error(err);
            setError('Failed to add book to library.');
        }
    };

    return (
        <div>
            <h2>Book Search</h2>
            <form onSubmit={handleSearch}>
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
                <table>
                    <thead>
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
        </div>
    );
};

export default BookSearch;