import { Link } from "react-router-dom";

function NavBar() {
    return (
        <>
            <nav>
                <Link className="links" to={'/'}>Home</Link>
            </nav>
        </>
    )
}

export default NavBar;