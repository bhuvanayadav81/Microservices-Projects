package com.example.studentservice.responce;

import lombok.Data;

@Data
public class StudentResponce {
	
	int sid;
	String fname;
	String lname;
	int age;
	String email;
	
	Address Address;

}
