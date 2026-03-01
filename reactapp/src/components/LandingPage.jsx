import React from "react";
import { useNavigate } from "react-router-dom";
import "./LandingPage.css"; // import the CSS file

function LandingPage() {
  const navigate = useNavigate();

  return (
    <div className="landing-container">
      <div className="landing-overlay">
        <div className="landing-card">
          <h1 className="landing-title">Digital Document Vault</h1>
          <p className="landing-subtitle">
            Securely store, manage, and access all your important documents in one place.
          </p>
          <div className="landing-buttons">
            <button
              onClick={() => navigate("/login")}
              className="btn btn-login"
            >
              Login
            </button>
            <button
              onClick={() => navigate("/register")}
              className="btn btn-register"
            >
              Register
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}

export default LandingPage;
