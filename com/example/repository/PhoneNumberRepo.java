package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.PhoneNumber;

public interface PhoneNumberRepo extends JpaRepository<PhoneNumber,String>{

}
