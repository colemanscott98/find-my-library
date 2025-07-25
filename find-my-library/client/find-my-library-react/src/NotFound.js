import { Link } from "react-router-dom";

function NotFound() {
    
    return (
        <>
            <h2 id="not-found">
                <p>404</p>
                <p>The page you are looking for doesn't exist.</p>
            </h2>
            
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

export default NotFound;
