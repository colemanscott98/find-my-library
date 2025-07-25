import { Link, useNavigate } from "react-router-dom";
import "./css/AdminAccount.css";

function AdminAccount() {
    const navigate = useNavigate();

    const signOut = () => {
        if (window.confirm(
            'Are you sure you want to sign out?')) {
            // Remove token and roles from localStorage
            localStorage.removeItem("jwt_token");
            localStorage.removeItem("roles");
            // Dispatch custom event to notify Navbar of login
            window.dispatchEvent(new Event("storageChange"));
            navigate("/");
        }
    }

    return (
        <>
            <header id="admin" />
            <section className="admin-container">
                <div className="line"></div>
                <h2>View Books Checked Out</h2>
                <div className="mt-4 ml-2">
                    <Link
                        type="button"
                        to={'/account/user/checked-out-books'}
                        className="btn btn-info btn-lg"
                    >
                        View books
                    </Link>
                </div>
                <h2>Manage Library</h2>
                <div className="mt-4 ml-2">
                    <Link
                        type="button"
                        to={'/account/admin/manage'}
                        className="btn btn-success btn-lg"
                    >
                        Manage
                    </Link>
                </div>
                <h2>Sign Out</h2>
                <div className="mt-4 ml-2">
                    <button
                        className="btn btn-danger btn-lg mt-4 mr-4"
                        onClick={signOut}
                    >
                        Sign Out
                    </button>
                </div>
            </section>
            <div>&nbsp;</div>
            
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

export default AdminAccount;