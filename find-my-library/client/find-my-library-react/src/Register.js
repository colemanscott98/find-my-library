import { useState } from "react";
import { useNavigate } from "react-router-dom";

const LOGIN_INFORMATION_DEFAULT = {
    username: "",
    password: ""
}

function Register() {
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

    const registerUser = (event) => {
        event.preventDefault();
        const credentialsObject = {
                        username: loginInfo.username,
                        password: loginInfo.password 
                    };
        const init = {
                method: "POST",
                headers: {
                "Content-Type": "application/json"
                },
                body: JSON.stringify(credentialsObject)
            };

        fetch("http://localhost:8080/api/user/register", init)
        .then((response) => {
            console.log(response);
            if(response.status === 201){
                window.alert("User successfully registered.");
                //redirects to user page to log in
                navigate("/login");
            }
            else{
                return response.json()//Promise.reject(`Unexpected Status Code of ${response.status}`);
            }
        })
        .then(data=>setErrors(data))
        .catch(() =>{
            setErrors(["Failed"]);
            console.log("Register Error");
        });
    }

    return (
        <>
            <header id="register"/>
            <section>
                <div className="line"></div>
                <h2>Register</h2>
                {errors.length > 0 &&
                <div id = "errors" className="alert alert-danger">
                    <h3>Errors: </h3>
                    <ul>
                        {errors.map((error)=>(<li key = {error}>{error}</li>))}
                    </ul>
                </div>
                }
                <form onSubmit={registerUser}>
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

export default Register;