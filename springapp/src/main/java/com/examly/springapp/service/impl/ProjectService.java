package com.examly.springapp.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.examly.springapp.entity.AccessControl;
import com.examly.springapp.entity.AuditLog;
import com.examly.springapp.entity.Document;
import com.examly.springapp.entity.EncryptionKey;
import com.examly.springapp.entity.User;
import com.examly.springapp.repository.AccessControlRepo;
import com.examly.springapp.repository.AuditLogRepo;
import com.examly.springapp.repository.DocumentRepo;
import com.examly.springapp.repository.UserRepo;
import com.examly.springapp.repository.EncryptionKeyRepo;

import java.net.URI;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private DocumentRepo repo;
    @Autowired
    private UserRepo repo1;
    @Autowired
    private AuditLogRepo repo2;
    @Autowired
    private AccessControlRepo repo3;
    @Autowired
    private EncryptionKeyRepo repo4;

    private final Path storage = Paths.get("uploads");
    
    //documentupload
   public Document uploadDocument(String title, String category, MultipartFile file) throws Exception {
    Files.createDirectories(storage);
    Path targetPath = storage.resolve(file.getOriginalFilename());
    Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
    Document doc = new Document();
    doc.setDocumentTitle(title);
    doc.setCategory(category);
    doc.setFileName(file.getOriginalFilename());
    doc.setLocation(targetPath.toString());
    return repo.save(doc);
}


    //listingdocuments
    public List<Document> getAllDocuments() {
        return repo.findAll();
    }

    //download
    public Resource downloadDocument(Long id) throws Exception {
        Document doc = repo.findById(id).get();
        Path path = Paths.get(doc.getLocation());
        return new UrlResource(path.toUri());
    }

    //deldocument 
    public String deleteDocument(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Document deleted successfully";
        } else {
            return "Document not found";
        }
    }

//USER
    public User addUser(User user) {
        return repo1.save(user);
    }

    public List<User> getAllUsers() {
        return repo1.findAll();
    }

    public User getUserById(Long id) {
        return repo1.findById(id).orElse(null);
    }

    public User updateUser(Long id, User userDetails) {
        if (repo1.existsById(id)) {
            userDetails.setId(id);
            return repo1.save(userDetails);
        }
        return null;
    }

    public String deleteUser(Long id) {
        if (repo1.existsById(id)) {
            repo1.deleteById(id);
            return "User deleted successfully";
        }
        return "User not found";
    }

//AUDITLOG
 public AuditLog createLog(Long userId, String action, Long documentId, String ipAddress, String details) {
        AuditLog log = new AuditLog();
        log.setUserId(userId);
        log.setAction(action);
        log.setDocumentId(documentId);
        log.setIpAddress(ipAddress);
        log.setDetails(details);
        log.setTimestamp(LocalDateTime.now());
        return repo2.save(log);
    }

    public List<AuditLog> getAllLogs() {
        return repo2.findAll();
    }

   public List<AuditLog> getLogsByUser(Long userId) {
    return repo2.findByUserId(userId);
}

public List<AuditLog> getLogsByDocument(Long documentId) {
    return repo2.findByDocumentId(documentId);
}

//AccessControl

    public AccessControl addAccessControl(AccessControl ac) {
        return repo3.save(ac);
    }

    public List<AccessControl> getAllAccessControls() {
        return repo3.findAll();
    }

    public AccessControl getAccessControl(Long id) {
        return repo3.findById(id).orElse(null);
    }

    public AccessControl updateAccessControl(Long id, AccessControl ac) {
        if (repo.existsById(id)) {
            ac.setId(id);
            return repo3.save(ac);
        }
        return null;
    }

    public String deleteAccessControl(Long id) {
        if (repo3.existsById(id)) {
            repo3.deleteById(id);
            return "AccessControl deleted successfully";
        }
        return "AccessControl not found";
    }

    //EncryptionKey
    public EncryptionKey addEncryptionKey(EncryptionKey key) {
        key.setCreatedDate(LocalDateTime.now());
        return repo4.save(key);
    }

    public List<EncryptionKey> getAllEncryptionKeys() {
        return repo4.findAll();
    }

    public EncryptionKey getEncryptionKey(Long id) {
        return repo4.findById(id).orElse(null);
    }

    public List<EncryptionKey> getKeysByStatus(String status) {
        return repo4.findByStatus(status);
    }

    public List<EncryptionKey> getKeysByOwner(String owner) {
        return repo4.findByKeyOwner(owner);
    }

    public EncryptionKey updateEncryptionKey(Long id, EncryptionKey newKey) {
        if (repo.existsById(id)) {
            newKey.setId(id);
            return repo4.save(newKey);
        }
        return null;
    }

    public String deleteEncryptionKey(Long id) {
        if (repo4.existsById(id)) {
            repo4.deleteById(id);
            return "EncryptionKey deleted successfully";
        }
        return "EncryptionKey not found";
    }
}


