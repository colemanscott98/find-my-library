import { Link, useNavigate } from "react-router-dom";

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
            <section>
                <div className="line"></div>
                <h2>Donation Total</h2>
                <h2>View Books Checked Out</h2>
                <div className="mt-4 ml-2">
                    <Link
                        type="button"
                        to={'/account/user/checked-out-books'}
                        className="btn btn-info"
                    >
                        View books
                    </Link>
                </div>
                <h2>Checkout Books</h2>
                <div className="mt-4 ml-2">
                    <Link
                        type="button"
                        to={'/account/user/checkout'}
                        className="btn btn-secondary"
                    >
                        Checkout
                    </Link>
                </div>
                <h2>Manage Library</h2>
                <div className="mt-4 ml-2">
                    <Link
                        type="button"
                        to={'/account/admin/manage'}
                        className="btn btn-success"
                    >
                        Manage
                    </Link>
                </div>
                <h2>Sign Out</h2>
                <div className="mt-4 ml-2">
                    <button
                        className="btn btn-danger mt-4 mr-4"
                        onClick={signOut}
                    >
                        Sign Out
                    </button>
                </div>
            </section>
            <div>&nbsp;</div>
            <div class="footer2">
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