import { Link } from "react-router-dom";

function AdminAccount() {

    const signOut = () => {
        console.log("Signed Out!");
    }

    return (
        <>
            <header id="admin"/>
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
        </>
    )
}

export default AdminAccount;