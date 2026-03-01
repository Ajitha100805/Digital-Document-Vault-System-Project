// Upload a document
export const uploadDocument = async (formData) => {
  const response = await fetch("http://localhost:8080/api/documents", {
    method: "POST",
    body: formData, // multipart/form-data handled automatically
  });

  if (!response.ok) {
    const errorText = await response.text();
    throw new Error(errorText || "Upload failed");
  }

  return await response.json();
};

// Get all documents
export const getDocuments = async () => {
  const response = await fetch("http://localhost:8080/api/documents");
  if (!response.ok) throw new Error("Failed to fetch documents");
  return await response.json();
};

// Delete a document
export const deleteDocument = async (id) => {
  const response = await fetch(`http://localhost:8080/api/documents/${id}`, {
    method: "DELETE",
  });
  if (!response.ok) throw new Error("Delete failed");
};

// Download a document
export const downloadDocument = async (id) => {
  const response = await fetch(`http://localhost:8080/api/documents/${id}/download`);
  if (!response.ok) throw new Error("Download failed");
  return await response.blob();
};

// // ✅ Alias for tests (so tests using getDocuments will work)
// export { fetchDocuments as getDocuments };
