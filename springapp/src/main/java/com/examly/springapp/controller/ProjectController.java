package com.examly.springapp.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import com.examly.springapp.entity.AccessControl;
import com.examly.springapp.entity.AuditLog;
import com.examly.springapp.entity.Document;
import com.examly.springapp.entity.EncryptionKey;
import com.examly.springapp.entity.User;
import com.examly.springapp.repository.DocumentRepo;
import com.examly.springapp.service.impl.ProjectService;

@CrossOrigin(origins = {"http://localhost:8081"})
@RestController
@RequestMapping("/api")
public class ProjectController {

    @Autowired
    private ProjectService service;
     @Autowired
    private DocumentRepo documentRepo;   // ✅ correct repo injection

    // ✅ Pagination endpoint
   @GetMapping("/documents/page")
public Page<Document> getDocuments(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size
) {
    Pageable pageable = PageRequest.of(page, size);
    return documentRepo.findAll(pageable);
}

//DOCUMENTS
   @PostMapping("/documents")
   public Document uploadDocument(
        @RequestParam("documentTitle") String title,
        @RequestParam("category") String category,
        @RequestParam("file") MultipartFile file) throws Exception {
    return service.uploadDocument(title, category, file);
}


    @GetMapping("/documents")
    public List<Document> getAllDocuments() {
        return service.getAllDocuments();
    }

    @GetMapping("/documents/{id}")
    public Resource downloadDocument(@PathVariable Long id) throws Exception {
        return service.downloadDocument(id);
    }

    @DeleteMapping("/documents/{id}")
    public String deleteDocument(@PathVariable Long id) {
        return service.deleteDocument(id);
    }

    //USERS
    @PostMapping("/user")
    public User addUser(@RequestBody User user) {
        return service.addUser(user);
    }

    @GetMapping("/user")
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/user/{id}")
    public User getUserById(@PathVariable Long id) {
        return service.getUserById(id);
    }

    @PutMapping("/user/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return service.updateUser(id, user);
    }

    @DeleteMapping("/user/{id}")
    public String deleteUser(@PathVariable Long id) {
        return service.deleteUser(id);
    }

//AUDIT LOGS
    @PostMapping("/logs")
    public AuditLog createLog(@RequestParam Long userId,
                              @RequestParam String action,
                              @RequestParam(required = false) Long documentId,
                              @RequestParam(required = false) String ipAddress,
                              @RequestParam(required = false) String details) {
        return service.createLog(userId, action, documentId, ipAddress, details);
    }

    @GetMapping("/logs")
    public List<AuditLog> getAllLogs() {
        return service.getAllLogs();
    }

    @GetMapping("/logs/user/{userId}")
    public List<AuditLog> getLogsByUser(@PathVariable Long userId) {
        return service.getLogsByUser(userId);
    }

    @GetMapping("/logs/document/{documentId}")
    public List<AuditLog> getLogsByDocument(@PathVariable Long documentId) {
        return service.getLogsByDocument(documentId);
    }

    // ACCESS CONTROL
    @PostMapping("/access")
    public AccessControl addAccessControl(@RequestBody AccessControl ac) {
        return service.addAccessControl(ac);
    }

    @GetMapping("/access")
    public List<AccessControl> getAllAccessControls() {
        return service.getAllAccessControls();
    }

    @GetMapping("/access/{id}")
    public AccessControl getAccessControl(@PathVariable Long id) {
        return service.getAccessControl(id);
    }

    @PutMapping("/access/{id}")
    public AccessControl updateAccessControl(@PathVariable Long id, @RequestBody AccessControl ac) {
        return service.updateAccessControl(id, ac);
    }

    @DeleteMapping("/access/{id}")
    public String deleteAccessControl(@PathVariable Long id) {
        return service.deleteAccessControl(id);
    }

//EncryptionKey
    @PostMapping("/keys")
    public EncryptionKey createKey(@RequestBody EncryptionKey key) {
        return service.addEncryptionKey(key);
    }

    @GetMapping("/keys")
    public List<EncryptionKey> getAllKeys() {
        return service.getAllEncryptionKeys();
    }

    @GetMapping("/keys/{id}")
    public EncryptionKey getKeyById(@PathVariable Long id) {
        return service.getEncryptionKey(id);
    }

    @GetMapping("/status/{status}")
    public List<EncryptionKey> getKeysByStatus(@PathVariable String status) {
        return service.getKeysByStatus(status);
    }

    @GetMapping("/owner/{owner}")
    public List<EncryptionKey> getKeysByOwner(@PathVariable String owner) {
        return service.getKeysByOwner(owner);
    }

    @PutMapping("/{id}")
    public EncryptionKey updateKey(@PathVariable Long id, @RequestBody EncryptionKey key) {
        return service.updateEncryptionKey(id, key);
    }

    @DeleteMapping("/{id}")
    public String deleteKey(@PathVariable Long id) {
        return service.deleteEncryptionKey(id);
    }
}