import React, { useState } from "react";
import { registerUser } from "../services/AuthService";
import { useNavigate } from "react-router-dom";
 
function Register() {
 
  const navigate = useNavigate();
 
  const [user, setUser] = useState({
    name: "",
    email: "",
    password: "",
    role: "USER"
  });
 
  const handleRegister = () => {

    if(user.name.trim() === ""){
      alert("name is required");
      return;
    }
    if(user.email.trim() === ""){
      alert("Email is required");
      return;
    }
    if(user.email.includes("@")){
      alert("Enter valid email");
      return;
    }
    if(user.password.length < 6){
      alert("Password must be minimum 6 characters");
      return;
    }
 
    registerUser(user)
 
      .then(() => {
 
        alert("Registration Successful");
 
        navigate("/");
      })
 
      .catch(() => {
 
        alert("Registration Failed");
      });
  };
 
  return (
 
    <div className="container mt-5">
 
      <h2>User Registration</h2>
 
      <input
        className="form-control"
        placeholder="Enter Name"
 
        onChange={(e) =>
          setUser({
            ...user,
            name: e.target.value
          })
        }
      />
 
      <br />
 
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
 
      <select
        className="form-control"
 
        onChange={(e) =>
          setUser({
            ...user,
            role: e.target.value
          })
        }
      >
 
        <option>USER</option>
        <option>ADMIN</option>
 
      </select>
 
      <br />
 
      <button
        className="btn btn-success"
        onClick={handleRegister}
      >
        Register
      </button>
 
    </div>
  );
}
 
export default Register;
 