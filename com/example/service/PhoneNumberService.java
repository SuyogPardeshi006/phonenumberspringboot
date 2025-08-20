package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.model.PhoneNumber;
import com.example.repository.PhoneNumberRepo;

@Service
public class PhoneNumberService {

	private final PhoneNumberRepo pnr; 
	
	public PhoneNumberService(PhoneNumberRepo pnr)
	{
		this.pnr=pnr;
	}
	
	public List<PhoneNumber>getAll()
	{
		return pnr.findAll();
	}
	
	public PhoneNumber save(PhoneNumber phoneNumber)
	{
		return pnr.save(phoneNumber);
	}
	
	public void delete(String phoneNumber)
	{
		pnr.deleteById(phoneNumber);
	}
}
