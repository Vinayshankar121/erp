package com.erp.orgReg.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @ManyToOne
    @JoinColumn(name = "org_id")
    private OrgRegEntity organization;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private RoleEntity role;

    private String username;

    @Column(name = "password_hash")
    private String passwordHash;

    private String email;

    @Column(name = "mobile_number")
    private String mobileNumber;

    @Column(name = "recent_login_time")
    private LocalDateTime recentLoginTime;

    @Column(name = "last_password_change")
    private LocalDateTime lastPasswordChange;

    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

}