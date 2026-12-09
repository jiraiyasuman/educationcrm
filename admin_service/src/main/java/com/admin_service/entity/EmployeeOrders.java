package com.admin_service.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "employee_orders",
uniqueConstraints = {
		@UniqueConstraint(
				name = "uk_employee_order_assignment",
	            columnNames = {"order_id", "employee_email"}
				)
}
		)
@Getter
@Setter
@NoArgsConstructor
public class EmployeeOrders extends BaseEntity{
	@Id
	@Column(name = "order_id",nullable = false,length = 150)
	private String orderId;
	@Column(name="employee_email",nullable = false)
	private String employeeEmail;
	/**
	 * @param createdAt
	 * @param updatedAt
	 * @param createdBy
	 * @param updatedBy
	 * @param version
	 * @param orderId
	 * @param employeeEmail
	 */
	public EmployeeOrders(LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String updatedBy,
			long version, String orderId, String employeeEmail) {
		super(createdAt, updatedAt, createdBy, updatedBy, version);
		this.orderId = orderId;
		this.employeeEmail = employeeEmail;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getEmployeeEmail() {
		return employeeEmail;
	}
	public void setEmployeeEmail(String employeeEmail) {
		this.employeeEmail = employeeEmail;
	}
	@Override
	public String toString() {
		return "EmployeeOrders [orderId=" + orderId + ", employeeEmail=" + employeeEmail + "]";
	}
	/**
	 * @param createdAt
	 * @param updatedAt
	 * @param createdBy
	 * @param updatedBy
	 * @param version
	 */
	public EmployeeOrders(LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String updatedBy,
			long version) {
		super(createdAt, updatedAt, createdBy, updatedBy, version);
		// TODO Auto-generated constructor stub
	}
	public EmployeeOrders() {
		// TODO Auto-generated constructor stub
	}
	
	
}