import { Link, useNavigate } from "react-router-dom";

function Manage() {
    const navigate = useNavigate();

    const goBooks = () => {
        navigate('/account/admin/manage/books');
    }

    const goLibraries = () => {
        navigate('/account/admin/manage/libraries');
    }

    const goAdmin = () => {
        navigate('/account/admin');
    }
    return (
        <>
            <header id="manage"/>
            <section>
                <div className="line"></div>
                <h1>Manage</h1>
            </section>
            <div class="button-section">
                    <div className="userActions">
                        <h2>Books</h2>
                        <button
                            className="btn btn-success btn-lg mt-4 mr-4"
                            onClick={goBooks}
                        >
                            View Books
                        </button>
                    </div>

                    <div className="userActions">
                        <h2>Libraries</h2>
                        <button
                            className="btn btn-info btn-lg mt-4 mr-4"
                            onClick={goLibraries}
                        >
                            View Libraries
                        </button>
                    </div>

                    <div className="userActions">
                        <h2>Go Back</h2>
                        <button
                            className="btn btn-warning btn-lg mt-4 mr-4"
                            onClick={goAdmin}
                        >
                            Return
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

export default Manage;