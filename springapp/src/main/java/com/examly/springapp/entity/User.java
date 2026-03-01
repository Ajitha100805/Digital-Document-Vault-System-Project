package com.examly.springapp.entity;

import lombok.Data;
import java.time.LocalDateTime;
import javax.persistence.*;

@Data
@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "User_id")
    private Long id;

    @Column(name = "UserName")
    private String username;

    @Column(name = "Email")
    private String email;

    @Column(name = "Password")
    private String password;

    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;

    @Column(name = "LastLogin")
    private LocalDateTime lastLogin;

    @Column(name = "isActive")
    private boolean isActive;

    // ❌ remove the manually written getEmail() and getPassword()
    // ✅ Lombok's @Data already generates them
}
