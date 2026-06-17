import React, { useState } from "react";
import { loginUser } from "../services/AuthService";
import { useNavigate, Link } from "react-router-dom";
 
function Login() {
 
  const navigate = useNavigate();
 
  const [user, setUser] = useState({
    email: "",
    password: ""
  });
 
  const handleLogin = () => {

    if(user.email.trim() === ""){
      alert("Email is required");
      return;
    }
    if(user.password.trim() === ""){
      alert("Password is required");
      return;
    }
 
    loginUser(user)
 
      .then((response) => {
 
        alert("Login Successful");
 
        navigate("/dashboard");
      })
 
      .catch(() => {
        alert("Invalid Credentials");
      });
  };
 
  return (
 
    <div className="container mt-5">
 
      <h2>User Login</h2>
 
      <input
        className="form-control"
        placeholder="Enter Email"
 
        onChange={(e) =>
          setUser({
            ...user,
            email: e.target.value
          })
        }
      />
 
      <br />
 
      <input
        className="form-control"
        type="password"
        placeholder="Enter Password"
 
        onChange={(e) =>
          setUser({
            ...user,
            password: e.target.value
          })
        }
      />
 
      <br />
 
      <button
        className="btn btn-primary"
        onClick={handleLogin}
      >
        Login
      </button>
 
      <br /><br />
 
      <Link to="/register">
 
        New User? Register
 
      </Link>
 
    </div>
  );
}
 
export default Login;
 