package com.example.addressservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.addressservice.model.Address;
import com.example.addressservice.repo.AddressRepo;

@Service
public class AddressService {
	@Autowired
	AddressRepo addressRepo;
	
	public Address getaddressbyid(int id) {
		return addressRepo.findAddressByStudentId(id).orElseThrow();
				}

	
	

}
