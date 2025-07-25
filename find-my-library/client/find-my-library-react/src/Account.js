import { Link, useNavigate } from "react-router-dom";
import "./css/Account.css";


function Account() {
    const navigate = useNavigate();

    const handleSignOut = () => {
    
    }

    return(
        <>
        <section className="user-container">
            <div className="mt-4 ml-2">
                <Link
                    type="button"
                    to={'/account/user'}
                    className="btn btn-info"
                >
                    I am a User
                </Link>
            </div>
            <div className="mt-4 ml-2">
                <Link
                    type="button"
                    to={'/account/admin'}
                    className="btn btn-secondary"
                >
                    I am an Admin
                </Link>
            </div>
            <div className="mt-4 ml-2">
                <button
                    className="btn btn-warning"
                    onClick={() => handleSignOut()}
                >
                    Sign Out
                </button>
            </div>
        </section>
        </>
    )
}

export default Account;