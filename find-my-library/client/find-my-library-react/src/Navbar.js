import { Link } from "react-router-dom";

function NavBar() {
    return (
        <>
            <nav>
                <Link className="links" to={'/'}>Home</Link>
                <Link className="links" to={'/login'}>Login</Link>
                <Link className="links" to={'/account'}>Account</Link>
                <Link className="links" to={'/book-search'}>Book Search</Link>
                <Link className="links" to={'/find-a-library'}>Find a Library</Link>
                <Link className="links" to={'/donate-a-book'}>Donate a Book</Link>
                <Link className="links" to={'/about-us'}>About Us</Link>
            </nav>
        </>
    )
}

export default NavBar;