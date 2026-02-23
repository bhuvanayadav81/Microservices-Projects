package com.example.studentservice.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.studentservice.model.Student;
import com.example.studentservice.repo.StudentRepo;
import com.example.studentservice.responce.Address;
import com.example.studentservice.responce.StudentResponce;

//service layer is to maintain business logic



@Service
public class StudentService {
	@Autowired
	StudentRepo studentrepo;
	
	@Autowired
	ModelMapper modelMapper;
	@Autowired
	RestTemplate restTemplate; 
	
	//get student info
	public List<Student>getAllStudents(){
	return studentrepo.findAll();
	 }
	//get student
	public StudentResponce getStudent(int sid) {
		Student student = studentrepo.findById(sid).orElseThrow();
		
		 StudentResponce studentresponce =
		            modelMapper.map(student, StudentResponce.class);

		 
		   Address address = restTemplate.getForObject("http://localhost:8181/api/v1/getadd/{id}",Address.class,sid);

	    studentresponce.setAddress(address);
	    return studentresponce;
	    
	
		
		
	}
	 
	
	
	

}
