import { useState } from "react";

const LOGIN_INFORMATION_DEFAULT = {
    username: "",
    password: ""
}

function Login() {
    // State Variables
    const [loginInfo, setLoginInfo] = useState(LOGIN_INFORMATION_DEFAULT);
    const [errors, setErrors] = useState([]);

    // Method for handling changes to the search area form field
    const handleChange = (event) => {
        const newLoginInfo = {...loginInfo};

        newLoginInfo[event.target.name] = event.target.value;
        console.log(newLoginInfo);
        // Update states with the modified copy
        setLoginInfo(newLoginInfo);
    }

    const authenticateLoginInformation = () => {
        // Not sure what to do here
    }

    return (
        <>
            <header id="login"/>
            <section>
                <div class="line"></div>
                <h2>Sign In</h2>
                <form onSubmit={authenticateLoginInformation}>
                    <div className="container">
                        <label htmlFor="username">Username</label>
                        <input 
                            id="username"
                            name="username"
                            className="form-control"
                            placeholder="Enter Username"
                            onChange={handleChange}
                            required
                        >
                        </input>
                        <label htmlFor="password">Password</label>
                        <input
                            id="password"
                            name="password"
                            className="form-control"
                            placeholder="Enter Password"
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

                    </div>
                </form>
            </section>
        </>
    )
}

export default Login;