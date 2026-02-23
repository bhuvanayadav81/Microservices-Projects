package com.example.addressservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.addressservice.model.Address;
import com.example.addressservice.service.AddressService;

@RestController
@RequestMapping("api/v1")

public class AdressController {
	@Autowired
	AddressService 	addressservice;
	
	@GetMapping("getadd/{id}")
		public Address getaddressbyid(@PathVariable int id) {
			return addressservice.getaddressbyid(id);
		}
	

}
