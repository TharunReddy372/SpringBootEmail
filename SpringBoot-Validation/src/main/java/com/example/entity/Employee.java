package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public int Emp_id;

	@NotBlank(message = "Employee name can't be Empty")
	private String Emp_name;

	@Min(value = 18, message = "Minimum working age is 18")
	@Max(value = 60, message = "Maximum working age is 60")
	@NotNull(message = "Age Cannot be Null must and should fill age")
	private int age;

	@NotEmpty(message = "Mobile Number cannot be empty")
	private String mobileNumber;

	@Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$", message = "Invalid format. Must be 5 uppercase letters, 4 digits, followed by 1 uppercase letter")
	@NotNull(message = "Need to fill this")
	private String Pan;

	@Email(message = "Please enter a valid EmailID")
	@NotNull(message = "Email must not be empty")
	private String emailId;

	@Size(min = 10, max = 100)
	@NotNull(message = "Address should fill compulsory")
	private String Address;

	@Pattern(regexp = "^[0-9]{6}$", message = "Pincode must be 6 digit number")
	@NotBlank(message = "Pincode cannot be null")
	private String Pincode;

	public int getEmp_id() {
		return Emp_id;
	}

	public void setEmp_id(int emp_id) {
		Emp_id = emp_id;
	}

	public String getEmp_name() {
		return Emp_name;
	}

	public void setEmp_name(String emp_name) {
		Emp_name = emp_name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getPan() {
		return Pan;
	}

	public void setPan(String pan) {
		Pan = pan;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	public String getPincode() {
		return Pincode;
	}

	public void setPincode(
			@Pattern(regexp = "^[0-9]{6}$", message = "Pincode must be 6 digit number") @NotNull(message = "Pincode cannot be null") String pincode) {
		Pincode = pincode;
	}

}
