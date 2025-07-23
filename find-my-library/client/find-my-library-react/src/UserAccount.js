import { Link } from "react-router-dom";

function UserAccount() {
    return (
        <>
            <header id="user"/>
            <section>
                <div class="line"></div>
                <h2>Donation Total</h2>
                <h2>View Books Checked Out</h2>
                <div className="mt-4">
                    <Link
                        type="button"
                        to={'/account/user/checked-out-books'}
                        className="btn btn-info"
                    >
                        View books
                    </Link>
                </div>
                <h2>Checkout Books</h2>
                <div className="mt-4">
                    <Link
                        type="button"
                        to={'/account/user/checkout'}
                        className="btn btn-secondary"
                    >
                        Checkout
                    </Link>
                </div>
            </section>
        </>
    )
}

export default UserAccount;