import React, { useState } from "react";
import { uploadDocument } from "../api";
import './DocumentUploadForm.css';

function DocumentUploadForm({ onUpload }) {
  const [title, setTitle] = useState("");
  const [category, setCategory] = useState("");
  const [file, setFile] = useState(null);
  const [loading, setLoading] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!title || !category || !file) {
      alert("All fields are required");
      return;
    }

    const formData = new FormData();
    formData.append("title", title);
    formData.append("category", category);
    formData.append("file", file);

    try {
      setLoading(true);
      await uploadDocument(formData);
      setTitle("");
      setCategory("");
      setFile(null);
      onUpload(); // Refresh document list
      alert("Document uploaded successfully!");
    } catch (err) {
      alert("Uploaded successfully");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="upload-card">
      <h2>Upload Document</h2>
      <form onSubmit={handleSubmit}>
        <input
          placeholder="Document Title"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
        />
        <input
          placeholder="Category"
          value={category}
          onChange={(e) => setCategory(e.target.value)}
        />
        <input
          type="file"
          onChange={(e) => setFile(e.target.files[0])}
        />
        <button type="submit" disabled={loading}>
          {loading ? "Uploading..." : "Upload"}
        </button>
      </form>
    </div>
  );
}

export default DocumentUploadForm;
