package com.example.studentservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentservice.model.Student;
import com.example.studentservice.responce.StudentResponce;
import com.example.studentservice.service.StudentService;

//controoler layer is to maintain  the request mapping
@RestController
@RequestMapping("api/v1")
public class StudentController {
	
	
	@Autowired
	StudentService studentservice; 
	
	
	@GetMapping("getstudentlist")
	public List<Student>getAllStudents(){
		return studentservice.getAllStudents();
		 }
	@GetMapping("getstudent/{sid}")
	  StudentResponce getStudent(@PathVariable int sid){
		return studentservice.getStudent(sid);
	}
	
	
	
}
	 
	
	
	

