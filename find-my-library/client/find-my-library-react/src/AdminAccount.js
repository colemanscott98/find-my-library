import { Link } from "react-router-dom";

function AdminAccount() {
    return (
        <>
            <header id="admin"/>
            <section>
                <div class="line"></div>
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
            </section>
        </>
    )
}

export default AdminAccount;