import React from "react";
import { useNavigate } from "react-router-dom";
import "./Home.css";

function Home({ documents, error, onLogout }) {
  const navigate = useNavigate();
  const user = JSON.parse(localStorage.getItem("user"));

  const utilities = [
    { name: "Drive", color: "#6366F1" },
    { name: "My Activity", color: "#10B981" },
    { name: "Verifiable Credential", color: "#F59E0B" },
    { name: "My Consent", color: "#F43F5E" },
    { name: "Scan QR", color: "#3B82F6" },
  ];

  const folders = [
    { name: "Govt Certificates", description: "Official document issued by a government authority.", color: "#6366F1" },
    { name: "Graduation", description:"Awarded Academic qualification .", color: "#10B981" },
    { name: "Liscenses", description: "Legal permission granted by an authority.", color: "#F59E0B" },
    { name: "Registrations", description: "Formal recording.", color: "#F43F5E" },
  ];

  const recentDocs = [
    { title: "Covid Vaccine Certification",preview: "", collaborators: 3 },
    { title: "Ration Card",collaborators: 2 },
    { title: "Income Certificate",collaborators: 2 },
    { title: "PAN Verfication",collaborators: 4 },
  ];

  return (
    <div className="home-container">
      {/* Sidebar */}
      <aside className="sidebar">
        <h2 className="logo">DigiVault</h2>
        <nav>
          <button onClick={() => navigate("/home")}>🏠 Dashboard</button>
          <button onClick={() => navigate("/upload")}>⬆️ Upload</button>
          <button onClick={() => navigate("/documents")}>📂 Documents</button>
          <button onClick={() => navigate("/login")}>🚪 Logout</button>
        </nav>
      </aside>

      {/* Main Dashboard */}
      <main className="dashboard">
        {/* Top Header */}
        <div className="dashboard-header">
          <h1>Welcome, {user?.username || "User"} 👋</h1>
        </div>

     {/* DigiVault Utility Section */}
        <div className="utilities-grid">
          {utilities.map((util) => (
            <div
              key={util.name}
              className="utility-card"
              style={{ backgroundColor: util.color }}
              onClick={() => navigate("/" + util.name.toLowerCase().replace(/\s/g, ""))}
            >
              <p>{util.name}</p>
            </div>
          ))}
        </div>

        {/* Folder Section */}
        <section className="folders-section">
          <h2>Folders</h2>
          <div className="folders-grid">
            {folders.map((folder) => (
              <div key={folder.name} className="folder-card" style={{ backgroundColor: folder.color }}>
                <h3>{folder.name}</h3>
                <p>{folder.description}</p>
              </div>
            ))}
          </div>
        </section>

        {/* Recent Documents */}
        <section className="recent-section">
          <h2>Recent Documents</h2>
          <div className="recent-grid">
            {recentDocs.map((doc) => (
              <div key={doc.title} className="recent-card">
                <div className="recent-preview">
                  {/* Placeholder preview */}
                  <div className="preview-box"></div>
                </div>
                <div className="recent-info">
                  <h4>{doc.title}</h4>
                  <p>{doc.type}</p>
                  <p>{doc.collaborators} collaborators</p>
                </div>
              </div>
            ))}
          </div>
        </section>
      </main>
    </div>
  );
}

export default Home; 