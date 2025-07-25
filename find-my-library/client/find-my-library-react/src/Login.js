import { useState } from "react";
import axios from "axios";
import { Link, useNavigate } from "react-router-dom";

const LOGIN_INFORMATION_DEFAULT = {
    username: "",
    password: ""
}

function Login() {
    // State Variables
    const [loginInfo, setLoginInfo] = useState(LOGIN_INFORMATION_DEFAULT);
    const [errors, setErrors] = useState([]);
    const navigate = useNavigate();

    // Method for handling changes to the search area form field
    const handleChange = (event) => {
        const newLoginInfo = {...loginInfo};

        newLoginInfo[event.target.name] = event.target.value;
        console.log(newLoginInfo);
        // Update states with the modified copy
        setLoginInfo(newLoginInfo);
    }

    const authenticateLoginInformation = async (event) => {
        event.preventDefault();

        try {
            const response = await axios.post("http://localhost:8080/api/user/authenticate", 
                {
                    username: loginInfo.username,
                    password: loginInfo.password,
                }
            );
            console.log(response.data);
            var { jwt_token, roles, userId } = response.data;

            localStorage.setItem("jwt_token", jwt_token);
            localStorage.setItem("roles", JSON.stringify(roles));
            localStorage.setItem("appUserId", userId)

            // Dispatch custom event to notify Navbar of login
            window.dispatchEvent(new Event("storageChange"));
            
            if (roles.includes("ROLE_ADMIN")) {
                navigate("/account/admin");
            } else if (roles.includes("ROLE_USER")) {
                navigate("/account/user");
            }          

        } catch (error) {
            setErrors(["Failed"]);
            console.log("Login Error");
        }
    }

    return (
        <>
            <header id="login"/>
            <section>
                <div className="line"></div>
                {errors.length > 0 &&
                <div id = "errors" className="alert alert-danger">
                    <h3>Errors: </h3>
                    <ul>
                        {errors.map((error)=>(<li key = {error}>{error}</li>))}
                    </ul>
                </div>
                }
                <form onSubmit={authenticateLoginInformation}>

                    <div className="container">
                        <h2>Sign In</h2>
                        <hr/>
                        <h4>Username</h4>
                        <input 
                            id="username"
                            name="username"
                            className="form-control"
                            placeholder="Enter Username"
                            onChange={handleChange}
                            required
                        >
                        </input>
                        <div>&nbsp;</div>
                        <h4>Password</h4>
                        <input
                            id="password"
                            name="password"
                            className="form-control"
                            placeholder="Enter Password"
                            type="password"
                            onChange={handleChange}
                            required
                        >
                        </input>
                        <button
                            type="submit"
                            className="btn btn-success mt-4"
                        >
                            Submit
                        </button>
                        <hr/>
                        <Link to="/register" className="btn btn-success">
                            Register a new User
                        </Link>
                    </div>
                </form>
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

export default Login;