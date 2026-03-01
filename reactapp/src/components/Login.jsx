import React, { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import "./Login.css";

function Login({onLogin}) {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const handleLogin = (e) => {
    e.preventDefault();

    const storedUser = JSON.parse(localStorage.getItem("user"));

    if (storedUser && storedUser.username === username && storedUser.password === password) {
      localStorage.setItem("loggedInUser", username);
      if (onLogin) onLogin();
      navigate("/home");
    } else {
      alert("Invalid username or password. Please try again or register.");
    }
  };

  return (
    <div className="login-container">
      <div className="login-box">
        <div className="login-left">
          <img
            src="https://i0.wp.com/www.eliteimagingsystems.com/wp-content/uploads/2024/12/Elite-Imaging-Dec-2024-SEO-Blog-Image-Document-Management.png?fit=1000%2C667&ssl=1"
            alt="Login illustration"
          />
        </div>
        <div className="login-right">
          <h2>Hello Again!</h2>
          <p>Welcome back, you’ve been missed!</p>
          <form onSubmit={handleLogin}>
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
            <button type="submit">Sign In</button>
          </form>
          <p className="switch-text">
            Not a member? <Link to="/register">Register now</Link>
          </p>
        </div>
      </div>
    </div>
  );
}

export default Login;
