import { Link, useNavigate } from "react-router-dom";
import "./css/AdminAccount.css";

function UserAccount() {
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
            <header id="user" />
            <section className="user-container">
                <div className="line"></div>
            </section>

            <div class="button-section">
                    <div className="userActions">
                        <button
                            className="btn btn-danger btn-lg mt-4 mr-4"
                            onClick={signOut}
                        >
                            Sign Out
                        </button>
                    </div>
                </div>
            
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

export default UserAccount;