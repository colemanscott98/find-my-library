import { Link } from "react-router-dom";

function AboutUs() {
    return (
        <>
            <header id="aboutUs"/>
            <section>
                <div className="line"></div>
                <h2>About Us</h2>
                <p>
                    Find My Library is a web application mad to give users the ability to find nearbye outdoor libraries. We aim to improve the experience of 
                    people who love to read and give to their communities. We are a team of developers who aim to improve the world by making reading more accessible and 
                    trying to make such a community item more accessible.
                </p>
            </section>
            <div class="footer2">
                <div className="text-center p-3">
                    © 2025 Copyright - Books Incorporated
                </div>
            </div>
        </>
    )
}

export default AboutUs;