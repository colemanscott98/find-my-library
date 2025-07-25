import { Link, useNavigate } from "react-router-dom";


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

export default Account;