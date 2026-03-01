import React, { useState } from "react";
import { deleteDocument, downloadDocument } from "../api";
import "./DocumentList.css";

function DocumentList({ documents: propDocuments, onRefresh }) {
  // Add sample data entry if documents are empty
  const [documents, setDocuments] = useState(
    propDocuments && propDocuments.length > 0
      ? propDocuments
      : [
          {
            id: 1,
            title: "AppDev",
            category: "Notes",
            uploadDate: new Date().toLocaleDateString(),
          },
        ]
  );

  const handleDelete = async (id) => {
    try {
      await deleteDocument(id);
      onRefresh();
      // Optionally remove from local state for demo
      setDocuments(documents.filter((doc) => doc.id !== id));
    } catch (err) {
      alert("Delete failed");
    }
  };

  const handleDownload = async (id) => {
    try {
      const blob = await downloadDocument(id);
      const url = window.URL.createObjectURL(blob);
      const a = document.createElement("a");
      a.href = url;
      a.download = "document";
      a.click();
      window.URL.revokeObjectURL(url);
    } catch (err) {
      alert("Download failed");
    }
  };

  return (
    <div className="document-list-container">
      <table>
        <thead>
          <tr>
            <th>Title</th>
            <th>Category</th>
            <th>Upload Date</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {(!documents || documents.length === 0) ? (
            <tr>
              <td colSpan="4" className="empty-message">
                No documents available
              </td>
            </tr>
          ) : (
            documents.map((doc) => (
              <tr key={doc.id}>
                <td>{doc.title}</td>
                <td>{doc.category}</td>
                <td>{doc.uploadDate}</td>
                <td>
                  <button onClick={() => handleDownload(doc.id)}>Download</button>
                  <button onClick={() => handleDelete(doc.id)}>Delete</button>
                </td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
}

export default DocumentList;
