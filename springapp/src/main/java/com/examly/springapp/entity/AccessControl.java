package com.examly.springapp.entity;
import java.time.LocalDateTime;
import javax.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "access_controls")
public class AccessControl {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="AccessID")
    private Long id;
    @Column(name="DocumentID")
    private Long documentId;
    @Column(name="UserID")
    private Long userId;
    @Column(name="PermissionLevel")
    private String permissionLevel;
    @Column(name="AccessType")
    private String accessType;
    @Column(name="GrantedBy")
    private String grantedBy;
    @Column(name="GrantedDate")
    private LocalDateTime grantedDate;
    @Column(name="ExpiryDate")
    private LocalDateTime expiryDate;
    @Column(name="Conditions")
    private String conditions;
}
