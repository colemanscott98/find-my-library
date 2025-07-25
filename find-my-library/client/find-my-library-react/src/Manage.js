import { Link } from "react-router-dom";

function Manage() {
    return (
        <>
            <header id="manage"/>
            <section>
                <div className="line"></div>
                <h2>Manage</h2>
                <h2>Manage Books</h2>
                <div className="mt-4 ml-2">
                    <Link
                        type="button"
                        to={'/account/admin/manage/books'}
                        className="btn btn-info"
                    >
                        View Books
                    </Link>
                </div>
                <h2>Manage Libraries</h2>
                <div className="mt-4 ml-2">
                    <Link
                        type="button"
                        to={'/account/admin/manage/libraries'}
                        className="btn btn-secondary"
                    >
                        View Libraries
                    </Link>
                </div>
                <h2>Go Back</h2>
                <Link
                    className="btn btn-warning mb-4 ml-2"
                    to={'/account/admin'}
                >
                    Return 
                </Link>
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

export default Manage;