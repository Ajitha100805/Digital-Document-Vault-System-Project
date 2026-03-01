import React, { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import "./Register.css";

function Register({ onRegister }) {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const handleRegister = (e) => {
    e.preventDefault();

    const newUser = { username, password };
    localStorage.setItem("user", JSON.stringify(newUser));
    localStorage.setItem("loggedIn", "true"); 

    if (onRegister) onRegister();
    navigate("/home"); 
  };

  return (
    <div className="register-container">
      <div className="register-box">
        {/* Form (left side) */}
        <div className="register-left">
          <h2>Welcome!</h2>
          <p>Create your account to get started.</p>
          <form onSubmit={handleRegister}>
            <input
              type="text"
              placeholder="Enter username"
              value={username}
              onChange={(e) => setUsername(e.target.value)}
              required
            />
            <input
              type="password"
              placeholder="Enter password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              required
            />
            <button type="submit">Register</button>
          </form>
          <p className="switch-text">
            Already a member? <Link to="/login">Login here</Link>
          </p>
        </div>

        {/* Image (right side) */}
        <div className="register-right">
          <img
            src="https://i0.wp.com/www.eliteimagingsystems.com/wp-content/uploads/2024/12/Elite-Imaging-Dec-2024-SEO-Blog-Image-Document-Management.png?fit=1000%2C667&ssl=1"
            alt="Register illustration"
          />
        </div>
      </div>
    </div>
  );
}

export default Register;
