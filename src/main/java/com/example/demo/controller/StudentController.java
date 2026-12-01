package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Students;
import com.example.demo.repo.StudentRepo;
import com.example.demo.service.StudentDetails;
import com.example.demo.service.StudentServiceimpl;

@RestController
public class StudentController
{
	@Autowired  
	StudentDetails studentDetails;
	
	@PostMapping("addstudent")
	public String StudentAdding(@RequestBody Students s)
		{
		
		studentDetails.AddStudent(s);
		return"added";
		
	}
	@DeleteMapping("delete/{id}")
	public String StudentDeleting (@PathVariable int id) 
	{
		studentDetails.DeleteStudent(id);
		return"deleted";
	
	}

}
