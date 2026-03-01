import React, { useState, useEffect } from "react";
import DocumentUploadForm from "./DocumentUploadForm";
import DocumentList from "./DocumentList";
import { getDocuments } from "../api";
import "./DocumentsDashboard.css";

function DocumentDashBoard() {
  const [documents, setDocuments] = useState([]);

  // Fetch documents from API
  const fetchDocuments = async () => {
    const docs = await getDocuments();
    setDocuments(docs);
  };

  useEffect(() => {
    fetchDocuments();
  }, []);

  return (
    <div className="dashboard-container">
      {/* Upload Section */}
      <section className="upload-section">
        <h2>Upload Document</h2>
        <DocumentUploadForm onUpload={fetchDocuments} />
      </section>

      {/* Document List Section */}
      <section className="list-section">
        <h2>Documents</h2>
        <DocumentList documents={documents} onRefresh={fetchDocuments} />
      </section>
    </div>
  );
}

export default DocumentDashBoard;
