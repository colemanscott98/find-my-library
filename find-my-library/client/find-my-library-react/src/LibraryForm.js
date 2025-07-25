import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";

const LIBRARY_DEFAULT = {
    name: "",
    address: "",
    latitude: 0,
    longitude: 0
}

function LibraryForm() {
    // State Variables
    const [library, setLibrary] = useState(LIBRARY_DEFAULT);
    const [errors, setErrors] = useState([]);

    const url = "http://localhost:8080/api/library";
    const navigate = useNavigate();
    const token = localStorage.getItem("jwt_token");


    // Hook to access URL parameters (will extract an id if present)
    const {id} = useParams();

    // Load library data if editing an existing library
    // Run when the ID changes
    useEffect(() => {
        // An ID in the URL means we need to update and fetch the existing library
        if (id) {
            fetch(`${url}/${id}`, {
                headers: {
                    Authorization: `Bearer ${token}`
                }
            })
                .then(response => {
                    if (response.status === 200) { // Request has succeeded 
                        return response.json();
                    } else { // Request has failed
                        return Promise.reject(`Unexpected Status Code: ${response.status}`);
                    }
                })
                .then(data => 
                    // Set form state with the existing library information
                    setLibrary(data)
                )
                .catch(console.log)
        } else { // An ID doesn't exist, so we are setting library info to default
            setLibrary(LIBRARY_DEFAULT);
        }
    }, [id]) // [] tells useEffect to run once on page load/mount

    // Submission handler method for the library form
    const handleSubmit = (event) => {
        event.preventDefault();

        if (id) { // Update if an ID is present
            updateLibrary();
        } else { // No ID, so we add
            addLibrary();
        }
    }

    // Change handler method for the form fields
    const handleChange = (event) => {
        // Create a copy of the current state
        const newLibrary = {...library};

        newLibrary[event.target.name] = event.target.value;

        // Update states with the modified array
        setLibrary(newLibrary);
    }

    // CRUD Functions


    const updateLibrary = () => {
        // Assign the ID from the URL parameter
        library.library_id = id;

        const init = {
            method: 'PUT',
            headers: {
                Authorization: `Bearer ${token}`,
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(library)
        }

        fetch(`${url}/${id}`, init)
            .then(response => {
                if (response.status === 204) {
                    // 204 - No Content (Success)
                    // The API doesn't automatically return the updated object
                    // So we need to return ourselves
                    return null;
                } else if (response.status === 400) {
                    // 400 - Validation Error
                    return response.json();
                } else {
                    // Unexpected Error
                    return Promise.reject(`Unexpected status code: ${response.status}`);
                }
            })
            .then(data => {
                if (data) { 
                    // Did not update a library
                    // Validation Errors
                    setErrors(data);
                } else { 
                    // Successfully updated a library
                    // Navigate back to our libraries list
                    navigate('/find-a-library');
                }
            })
            .catch(console.log);

    }

    const addLibrary = () => {
        const init = {
            method: 'POST',
            headers: {
                Authorization: `Bearer ${token}`,
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(library)
        }

        fetch(`${url}`, init)
            .then(response => {
                if (response.status === 201 || response.status === 400) {
                    // 201 - Created
                    // 400 - Validation Error
                    //In either case we need the data
                    return response.json();
                } else {
                    // Unexpected Error
                    return Promise.reject(`Unexpected status code: ${response.status}`);
                }
            })
            .then(data => {
                if (data.libraryId) { // Successfully updated a library
                    // Navigate back to our libraries list
                    navigate('/find-a-library');
                } else { // Did not update a library
                    // Validation Errors
                    setErrors(data);
                }

            })
            .catch(console.log);


    }

    return (
        <>
            <header id="editLibrary"/>
            <section>
                <div class="line"></div>
                <h2 className="mb-4">
                    {id ? 'Update a Library' : 'Add a Library'}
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
                    <div className="container">
                    <form onSubmit={handleSubmit}>
                        <fieldset className="form-group">
                            <label htmlFor="name">Name</label>
                            <input 
                                id="name"
                                name="name"
                                type="text"
                                className="form-control"
                                value={library.name}
                                onChange={handleChange}
                            >
                            </input>
                        </fieldset>
                        <fieldset className="form-group">
                            <label htmlFor="address">Address</label>
                            <input 
                                id="address"
                                name="address"
                                type="text"
                                className="form-control"
                                value={library.address}
                                onChange={handleChange}
                            >
                            </input>
                        </fieldset>
                        <fieldset className="form-group">
                            <label htmlFor="latitude">Latitude</label>
                            <input 
                                id="latitude"
                                name="latitude"
                                type="number"
                                className="form-control"
                                value={library.latitude}
                                onChange={handleChange}
                            >
                            </input>
                        </fieldset>
                        <fieldset className="form-group">
                            <label htmlFor="longitude">Longitude</label>
                            <input 
                                id="longitude"
                                name="longitude"
                                type="number"
                                className="form-control"
                                value={library.longitude}
                                onChange={handleChange}
                            >
                            </input>
                        </fieldset>
                        <div className="mt-4">
                            <button
                                type="submit"
                                className="btn btn-success mt-4 mr-4 ml-2"
                            >
                                {id ? 'Update a Library' : 'Add a Library'}
                            </button>
                            <Link
                                type="button"
                                to={'/account/admin/manage/libraries'}
                                className="btn btn-danger mt-4"
                            >
                                Cancel
                            </Link>
                        </div>
                    </form>
                    </div>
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

export default LibraryForm;