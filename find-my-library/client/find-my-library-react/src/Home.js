import { Link } from "react-router-dom";

function Home() {
    return (
        <>
            <header id="home">
                <h1>Find My Library</h1>
            </header>
            <div className="container">
                <section className="about">
                    <h2>Our Mission Statement</h2>
                    <div className="line"></div>
                    <p>
                        Amet qui ad est deserunt id. Veniam eu laboris eiusmod aliquip officia irure. Lorem excepteur eiusmod anim ex ut nostrud et et cillum. Eiusmod nostrud occaecat labore ipsum nostrud ut aliqua dolor consequat nostrud id aliqua ex. Nulla laboris aute eiusmod adipisicing qui.
                        
                        Duis quis dolore commodo ut excepteur esse enim officia. Nostrud aliqua pariatur do enim irure aliquip deserunt ex magna. Ut do irure minim id voluptate. Est anim dolor aliqua velit in pariatur irure qui Lorem officia cillum commodo labore cupidatat. Laboris do aliquip excepteur quis incididunt occaecat ex.
                        
                    </p>
                    <div className="line"></div>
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
            </div>
        </>
    )
}

export default Home;