package com.examly.springapp.entity;
import javax.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "encryption_keys")
public class EncryptionKey {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="Id")
    private Long id;
    @Column(name="KeyId")
    private String keyId;
    @Column(name="EncryptedKey")
    private String encryptedKey;
    @Column(name="Algorithm")
    private String algorithm;
    @Column(name="KeyQwner")
    private String keyOwner;
    @Column(name="createdDate")
    private LocalDateTime createdDate;
    @Column(name="Status")
    private String status;
}
