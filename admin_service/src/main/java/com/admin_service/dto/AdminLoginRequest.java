package com.admin_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter@Setter@AllArgsConstructor@NoArgsConstructor@Builder
public class AdminLoginRequest {

	@NotBlank(message = "Name is required")
    @Size(min = 2, max = 150)
    private String name;

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 150)
    private String username;

    @NotBlank(message = "Mobile number is required")
    @Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Invalid Indian mobile number"
    )
    private String mobileNumber;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email address")
    @Size(max = 254)
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)"
               + "(?=.*[^a-zA-Z0-9\\s])\\S{8,15}$",
        message = "Password must contain 8 to 15 characters "
                + "with uppercase, lowercase, digit "
                + "and special character"
    )
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @NotBlank(message = "City is required")
    @Size(max = 150)
    private String city;

	/**
	 * @param name
	 * @param username
	 * @param mobileNumber
	 * @param email
	 * @param password
	 * @param city
	 */
	public AdminLoginRequest(@NotBlank(message = "Name is required") @Size(min = 2, max = 150) String name,
			@NotBlank(message = "Username is required") @Size(min = 3, max = 150) String username,
			@NotBlank(message = "Mobile number is required") @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Invalid Indian mobile number") String mobileNumber,
			@NotBlank(message = "Email is required") @Email(message = "Invalid email address") @Size(max = 254) String email,
			@NotBlank(message = "Password is required") @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9\\s])\\S{8,15}$", message = "Password must contain 8 to 15 characters with uppercase, lowercase, digit and special character") String password,
			@NotBlank(message = "City is required") @Size(max = 150) String city) {
		super();
		this.name = name;
		this.username = username;
		this.mobileNumber = mobileNumber;
		this.email = email;
		this.password = password;
		this.city = city;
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	/**
	 * 
	 */
	public AdminLoginRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "AdminLoginRequest [name=" + name + ", username=" + username + ", mobileNumber=" + mobileNumber
				+ ", email=" + email + ", password=" + password + ", city=" + city + "]";
	}
    
}
