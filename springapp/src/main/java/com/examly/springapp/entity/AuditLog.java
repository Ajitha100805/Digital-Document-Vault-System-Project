package com.examly.springapp.entity;
import java.time.LocalDateTime;
import javax.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "audit_logs")
public class AuditLog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="LogId")
    private Long id;
    @Column(name="UserId")
    private Long userId;
    @Column(name="Action")
    private String action;
    @Column(name="DocumentId")
    private Long documentId;
    @Column(name="TimeStamp")
    private LocalDateTime timestamp;
    @Column(name="IPaddress")
    private String ipAddress;
    @Column(name="Details")
    private String details;
}
