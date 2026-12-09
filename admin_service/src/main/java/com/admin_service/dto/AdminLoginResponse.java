package com.admin_service.dto;

import java.time.Instant;
import java.util.List;
import com.admin_service.entity.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter@Builder
public class AdminLoginResponse {

	private Long id;
    private String name;
    private String username;
    private String email;
    private AdminStatus status;
    private List<String> roles;
    private String accessToken;
    private String mobileNumber;
    private String tokenType = "Bearer";
    private long expiresIn;
    private Instant issuedAt;
    private Instant expiresAt;
    private String city;
    private boolean enable;
	/**
	 * 
	 */
	public AdminLoginResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	/**
	 * @param id
	 * @param name
	 * @param username
	 * @param email
	 * @param status
	 * @param roles
	 * @param accessToken
	 * @param mobileNumber
	 * @param tokenType
	 * @param expiresIn
	 * @param issuedAt
	 * @param expiresAt
	 * @param city
	 * @param enable
	 */
	public AdminLoginResponse(Builder builder) {
		super();
		this.id = id;
		this.name = name;
		this.username = username;
		this.email = email;
		this.status = status;
		this.roles = roles;
		this.accessToken = accessToken;
		this.mobileNumber = mobileNumber;
		this.tokenType = tokenType;
		this.expiresIn = expiresIn;
		this.issuedAt = issuedAt;
		this.expiresAt = expiresAt;
		this.city = city;
		this.enable = enable;
	}
	public static Builder builder() {
        return new Builder();
    }

    // ================= BUILDER CLASS =================

    public static class Builder {

        private Long id;
        private String name;
        private String username;
        private String email;
        private AdminStatus status;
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

        public Builder status(AdminStatus adminStatus) {
            this.status = adminStatus;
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

        public AdminLoginResponse build() {
            return new AdminLoginResponse(this);
        }
		
    }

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
	public AdminStatus getStatus() {
		return status;
	}
	public void setStatus(AdminStatus status) {
		this.status = status;
	}
	public List<String> getRoles() {
		return roles;
	}
	public void setRoles(List<String> roles) {
		this.roles = roles;
	}
	public String getAccessToken() {
		return accessToken;
	}
	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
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
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public boolean isEnable() {
		return enable;
	}
	public void setEnable(boolean enable) {
		this.enable = enable;
	}
	@Override
	public String toString() {
		return "AdminLoginResponse [id=" + id + ", name=" + name + ", username=" + username + ", email=" + email
				+ ", status=" + status + ", roles=" + roles + ", accessToken=" + accessToken + ", mobileNumber="
				+ mobileNumber + ", tokenType=" + tokenType + ", expiresIn=" + expiresIn + ", issuedAt=" + issuedAt
				+ ", expiresAt=" + expiresAt + ", city=" + city + ", enable=" + enable + "]";
	}
    
    
}
