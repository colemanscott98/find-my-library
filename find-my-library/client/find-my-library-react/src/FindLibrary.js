import { Link } from "react-router-dom";
import LibrariesList from "./LibrariesList";


function FindALibrary() {



    return (
        <>
            <header id="find"/>
            <section>
                <div className="line"></div>
                <h2>Find a Library</h2>
            </section>
            <LibrariesList/>
            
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

export default FindALibrary;