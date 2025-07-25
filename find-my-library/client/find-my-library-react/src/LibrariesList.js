import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { APIProvider } from "@vis.gl/react-google-maps";
import GoogleMap from "./GoogleMap";
import "./css/LibrariesList.css";

function LibrariesList() {
    const [libraries, setLibraries] = useState([]);
    const url = "http://localhost:8080/api/library";
    //const token = "eyJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJmaW5kLW15LWxpYnJhcnkiLCJzdWIiOiJ1c2VyQG1haWwuY29tIiwiYXV0aG9yaXRpZXMiOiJST0xFX1VTRVIiLCJleHAiOjE3NTMzOTk3MTh9.IBDTpvXMp1YS25bpY0z3nIdH6INm0YMfrrnjD3klRQ4"
    const token = localStorage.getItem("jwt_token");
    const navigate = useNavigate();
    const roles = JSON.parse(localStorage.getItem('roles') || '[]');
    const isAdmin = roles.includes('ROLE_ADMIN');

    // useEffect to fetch data when components mount
    useEffect(() => {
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
            .then(data => 
                // Set form state with the existing state data
                setLibraries(data)
            )
            .catch(console.log)
    }, [])

    const handleDeleteLibrary = (libraryId) => {

        if (window.confirm( 
            `Delete library?`)) {
            const init = {
                method: 'DELETE',
                headers: {
                Authorization: `Bearer ${token}`
                }
            }

            fetch(`${url}/${libraryId}`, init)
                .then(response => {
                    if (response.status === 204) {
                        // Create a copy of the array
                        // Remove the library
                        const newLibraries = libraries.filter(lib => lib.libraryId !== libraryId);

                        // Update the library state
                        setLibraries(newLibraries);
                    } else {
                        return Promise.reject(`Unexpected Status Code: ${response.status}`);
                    }
                })
                .catch(console.log)
        }
    }

    const handleOnClick = (libraryId) => {
    navigate(`/find-a-library/${libraryId}`); 
  };

    return (
        <>
            <section>
                <APIProvider apiKey={process.env.REACT_APP_GOOGLE_MAPS_API_KEY}>
                    <GoogleMap libraries={libraries}/>
                </APIProvider>
                <div className="line"></div>
                <h2 className="mb-4">Libraries</h2>
                {isAdmin && (<Link
                    className="btn btn-success mb-4 ml-2"
                    to={'/account/admin/manage/libraries/add'}
                >
                    Add Library 
                </Link>)}
                <Link
                    className="btn btn-warning mb-4 ml-2"
                    to={'/account/admin/manage'}
                >
                    Return 
                </Link>
                <table className="table table-striped table dark">
                    <thead className="thead-dark">
                        <tr>
                            <th>Name</th>
                            <th>Address</th>
                            <th>Latitude</th>
                            <th>Longitude</th>
                            <th>&nbsp;</th>
                        </tr>
                    </thead>
                    <tbody>
                    {libraries.map((library) => (
                        <tr key={library.libraryId}>
                            <td onClick={() => handleOnClick(library.libraryId)}>{library.name}</td>
                            <td>{library.address}</td>
                            <td>{library.latitude}</td>
                            <td>{library.longitude}</td>
                            <td>
                                {isAdmin && (
                                    <Link
                                        className="btn btn-warning mr-4"
                                        to={`/account/admin/manage/libraries/edit/${library.libraryId}`}
                                    >
                                        Update
                                    </Link>)}
                                {isAdmin && (<button
                                    className="btn btn-danger mr-4 ml-2"
                                    onClick={() => handleDeleteLibrary(library.libraryId)}
                                >
                                    Delete
                                </button>)}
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

export default LibrariesList;