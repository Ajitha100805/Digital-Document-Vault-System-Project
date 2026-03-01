package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.entity.EncryptionKey;
import java.util.List;

public interface EncryptionKeyRepo extends JpaRepository<EncryptionKey, Long> {
    List<EncryptionKey> findByStatus(String status);
    List<EncryptionKey> findByKeyOwner(String keyOwner);
}
