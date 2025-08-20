package com.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PhoneNumber {
	@Id
private String phone;

public String getPhone() {
	return phone;
}

public void setPhone(String phone) {
	this.phone = phone;
}


}