import { Link } from "react-router-dom";
import { useEffect, useState } from "react";

function Navbar() {

    const [_, setForceUpdate] = useState(0);
    const isLoggedIn = !!localStorage.getItem("jwt_token");
    const roles = JSON.parse(localStorage.getItem("roles") || "[]");

    useEffect(() => {
        const handleStorageChange = () => {
            setForceUpdate((prev) => prev + 1); // Trigger re-render
        };
        window.addEventListener("storageChange", handleStorageChange);
        return () => {
            window.removeEventListener("storageChange", handleStorageChange);
        };
    }, []);

    const getAccountPath = () => {
        if (roles.includes("ROLE_ADMIN")) {
            return "/account/admin";
        } else if (roles.includes("ROLE_USER")) {
            return "/account/user";
        } else {
            return "/login";
        }
    };

    return (
        <>
            <nav>
                <Link className="links" to={'/'}>Home</Link>
                {!isLoggedIn && <Link className="links" to="/login">Login</Link>}
                <Link className="links" to={`${getAccountPath()}`}>Account</Link>
                <Link className="links" to={'/book-search'}>Book Search</Link>
                <Link className="links" to={'/find-a-library'}>Find a Library</Link>
                <Link className="links" to={'/donate-a-book'}>Donate a Book</Link>
                <Link className="links" to={'/about-us'}>About Us</Link>
            </nav>
        </>
    )
}

export default Navbar;