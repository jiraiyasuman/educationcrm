package com.user_service.dto;

import java.time.Instant;
import java.util.List;

import com.user_service.entity.Role;
import com.user_service.entity.Status;

public class UserLoginResponse {

    private Long id;
    private String name;
    private String username;
    private String email;
    private Status status;
    private List<String> roles;
    private String accessToken;
    private String mobileNumber;
    private String tokenType = "Bearer";
    private long expiresIn;
    private Instant issuedAt;
    private Instant expiresAt;
    private String city;
    private boolean enable;

    // Default constructor
    public UserLoginResponse() {
    }

    // Private builder constructor
    private UserLoginResponse(Builder builder) {

        this.id = builder.id;
        this.name = builder.name;
        this.username = builder.username;
        this.email = builder.email;
        this.status = builder.status;
        this.roles = builder.roles;
        this.accessToken = builder.accessToken;
        this.tokenType = builder.tokenType;
        this.expiresIn = builder.expiresIn;
        this.issuedAt = builder.issuedAt;
        this.expiresAt = builder.expiresAt;
        this.mobileNumber=mobileNumber;
        this.city=city;
        this.enable= enable;
    }

    // Static builder method
    public static Builder builder() {
        return new Builder();
    }

    // ================= BUILDER CLASS =================

    public static class Builder {

        private Long id;
        private String name;
        private String username;
        private String email;
        private Status status;
        private List<String> roles;
        private String accessToken;
        private String mobileNumber;
        private String tokenType = "Bearer";
        private long expiresIn;
        private Instant issuedAt;
        private Instant expiresAt;
        private String city;
        private boolean enable;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder status(Status status) {
            this.status = status;
            return this;
        }
        public Builder enable(boolean enable) {
        	this.enable=enable;
        	return this;
        }
        public Builder mobileNumber(String mobileNumber) {
            this.mobileNumber = mobileNumber;
            return this;
        }
        public Builder roles(List<String> roles) {
            this.roles = roles == null
                    ? List.of()
                    : List.copyOf(roles);
            return this;
        }
     // Accepts a single Role enum
        public Builder roles(Role role) {

            this.roles = role == null
                    ? List.of()
                    : List.of(role.name());

            return this;
        }
        public Builder city(String city) {
        	this.city=city;
        	return this;
        }

        public Builder accessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        public Builder tokenType(String tokenType) {
            this.tokenType = tokenType;
            return this;
        }

        public Builder expiresIn(long expiresIn) {
            this.expiresIn = expiresIn;
            return this;
        }

        public Builder issuedAt(Instant issuedAt) {
            this.issuedAt = issuedAt;
            return this;
        }

        public Builder expiresAt(Instant expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        public UserLoginResponse build() {
            return new UserLoginResponse(this);
        }

		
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

	public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles == null
                ? List.of()
                : List.copyOf(roles);
    }
    
    public boolean isEnable() {
		return enable;
	}

	public void setEnable(boolean enable) {
		this.enable = enable;
	}

	public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(long expiresIn) {
        this.expiresIn = expiresIn;
    }

    public Instant getIssuedAt() {
        return issuedAt;
    }

    public void setIssuedAt(Instant issuedAt) {
        this.issuedAt = issuedAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }
    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
}