package com.example.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.PhoneNumber;
import com.example.service.PhoneNumberService;

@RestController
@CrossOrigin(origins="*")
@RequestMapping("/phoneNumber")
public class PhoneNumberController {
	private final PhoneNumberService pns;
	
	public PhoneNumberController(PhoneNumberService pns)
	{
		this.pns=pns;
	}
	
	@PostMapping
	public PhoneNumber addPhoneNUmber(@RequestBody PhoneNumber phoneNumber)
	{
		return pns.save(phoneNumber);
	}
	
	@GetMapping
	public List<PhoneNumber>getAllPhoneNumber()
	{
		return pns.getAll();
	}
	
	@DeleteMapping("/{phoneNumber}")
	public void DeletephoneNumber(@PathVariable String phoneNumber)
	{
		pns.delete(phoneNumber);
	}

}
