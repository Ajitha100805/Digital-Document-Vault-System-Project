// src/App.js
import React, { useState } from "react";
import { BrowserRouter as Router, Route, Routes, Navigate } from "react-router-dom";
import DocumentList from "./components/DocumentList";
import DocumentUploadForm from "./components/DocumentUploadForm";
import Register from "./components/Register";
import Login from "./components/Login";
import Home from "./components/Home";
import LandingPage from "./components/LandingPage"; // use your styled landing page

function App() {
  const [isAuthenticated, setIsAuthenticated] = useState(
    localStorage.getItem("loggedIn") === "true" // persist login across refresh
  );

  // Auth success handler
  const handleAuthSuccess = () => {
    setIsAuthenticated(true);
    localStorage.setItem("loggedIn", "true"); // persist session
  };

  return (
    <Router>
      <Routes>
        {/* Landing Page */}
        <Route path="/" element={<LandingPage />} />

        {/* Auth Pages */}
        <Route path="/login" element={<Login onLogin={handleAuthSuccess} />} />
        <Route path="/register" element={<Register onRegister={handleAuthSuccess} />} />

        {/* Home - Protected */}
        <Route
          path="/home"
          element={isAuthenticated ? <Home /> : <Navigate to="/" />}
        />

        {/* Other pages - require authentication */}
        <Route
          path="/documents"
          element={isAuthenticated ? <DocumentList /> : <Navigate to="/" />}
        />
        <Route
          path="/upload"
          element={isAuthenticated ? <DocumentUploadForm /> : <Navigate to="/" />}
        />

        {/* Fallback */}
        <Route path="*" element={<Navigate to="/" />} />
      </Routes>
    </Router>
  );
}

export default App;
