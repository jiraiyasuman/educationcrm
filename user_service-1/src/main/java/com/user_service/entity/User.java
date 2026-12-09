package com.user_service.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user")
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
        name = "name",
        nullable = false,
        length = 150
    )
    private String name;

    @Column(
        name = "username",
        nullable = false,
        unique = true,
        length = 150
    )
    private String username;

    @Column(
        name = "mobile_number",
        nullable = false,
        unique = true,
        length = 20
    )
    private String mobileNumber;

    @Column(
        name = "email",
        nullable = false,
        unique = true,
        length = 254
    )
    private String email;


    // ================= ACCOUNT VERIFICATION =================

    @Column(
        name = "enable",
        nullable = false
    )
    private boolean enable = false;

    @JsonIgnore
    @Column(
        name = "verification_code",
        unique = true,
        length = 255
    )
    private String verificationCode;

    @JsonIgnore
    @Column(name = "verification_code_expiry")
    private LocalDateTime verificationCodeExpiry;


    // ================= PASSWORD =================

    @JsonIgnore
    @Column(
        name = "password",
        nullable = false,
        length = 255
    )
    private String password;


    // ================= ACCOUNT LOCKING =================

    @Column(
        name = "is_account_non_locked",
        nullable = false
    )
    private boolean accountNonLocked = true;

    @Column(
        name = "failed_attempt",
        nullable = false
    )
    private int failedAttempt = 0;

    @Column(name = "lock_time")
    private LocalDateTime lockTime;


    // ================= ACCOUNT BANNING =================

    @Column(
        name = "ban_status",
        nullable = false
    )
    private boolean banStatus = false;


    // ================= ACCOUNT STATUS =================

    @Enumerated(EnumType.STRING)
    @Column(
        name = "status",
        nullable = false,
        length = 30
    )
    private Status status = Status.ACTIVE;


    // ================= PERSONAL INFORMATION =================

    @Column(
        name = "city",
        nullable = false,
        length = 150
    )
    private String city;


    // ================= AUTHORIZATION =================

    @Enumerated(EnumType.STRING)
    @Column(
        name = "role",
        nullable = false,
        length = 30
    )
    private Role role = Role.USER;


    // ================= NO-ARG CONSTRUCTOR =================

   


    // ================= BASE ENTITY CONSTRUCTOR =================

    public User(
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            String createdBy,
            String updatedBy,
            long version) {

        super(
            createdAt,
            updatedAt,
            createdBy,
            updatedBy,
            version
        );
    }


    // ================= PARAMETERIZED CONSTRUCTOR =================

    public User(
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            String createdBy,
            String updatedBy,
            long version,
            Long id,
            String name,
            String username,
            String mobileNumber,
            String email,
            boolean enable,
            String verificationCode,
            LocalDateTime verificationCodeExpiry,
            String password,
            boolean accountNonLocked,
            int failedAttempt,
            LocalDateTime lockTime,
            boolean banStatus,
            Status status,
            String city,
            Role role) {

        super(
            createdAt,
            updatedAt,
            createdBy,
            updatedBy,
            version
        );

        this.id = id;
        this.name = name;
        this.username = username;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.enable = enable;
        this.verificationCode = verificationCode;
        this.verificationCodeExpiry = verificationCodeExpiry;
        this.password = password;
        this.accountNonLocked = accountNonLocked;
        this.failedAttempt = failedAttempt;
        this.lockTime = lockTime;
        this.banStatus = banStatus;
        this.status = status;
        this.city = city;
        this.role = role;
    }


    // ================= GETTERS AND SETTERS =================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getVerificationCode() {
        return verificationCode;
    }

    public void setVerificationCode(
            String verificationCode) {

        this.verificationCode = verificationCode;
    }

    public LocalDateTime getVerificationCodeExpiry() {
        return verificationCodeExpiry;
    }

    public void setVerificationCodeExpiry(
            LocalDateTime verificationCodeExpiry) {

        this.verificationCodeExpiry = verificationCodeExpiry;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isAccountNonLocked() {
        return accountNonLocked;
    }

    public void setAccountNonLocked(
            boolean accountNonLocked) {

        this.accountNonLocked = accountNonLocked;
    }

    public int getFailedAttempt() {
        return failedAttempt;
    }

    public void setFailedAttempt(int failedAttempt) {
        this.failedAttempt = failedAttempt;
    }

    public LocalDateTime getLockTime() {
        return lockTime;
    }

    public void setLockTime(LocalDateTime lockTime) {
        this.lockTime = lockTime;
    }

    public boolean isBanStatus() {
        return banStatus;
    }

    public void setBanStatus(boolean banStatus) {
        this.banStatus = banStatus;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }


    // ================= SECURE TO STRING =================

    @Override
    public String toString() {

        return "User [id=" + id + "]";
    }
}