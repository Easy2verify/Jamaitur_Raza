package com.example.springboot_rest_api;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Registration {
	
	 	
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	   
	 	@Id
	 	@Column(name="ID")
	 	private Long id;
	 	
	    @Column(name="First Name")
	    private String firstName;
	    @Column(name="Last Name")
	    private String lastName;
	    @Column(name="Age")
	    private int age;
	    @Column(name="Address")
	    private String address;
	    @Column(name="Phone Number")
	    private String phoneNumber;
	    
	    @Column(name="Amount")
	    private double amount;
		
	    
	    
	    public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getFirstName() {
			return firstName;
		}
		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}
		public String getLastName() {
			return lastName;
		}
		public void setLastName(String lastName) {
			this.lastName = lastName;
		}
		public int getAge() {
			return age;
		}
		public void setAge(int age) {
			this.age = age;
		}
		public String getPhoneNumber() {
			return phoneNumber;
		}
		public void setPhoneNumber(String phoneNumber) {
			this.phoneNumber = phoneNumber;
		}
		public double getAmount() {
			return amount;
		}
		public void setAmount(double amount) {
			this.amount = amount;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		
		

	   


}
