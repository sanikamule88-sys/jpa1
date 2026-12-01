package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Students;
import com.example.demo.repo.StudentRepo;

@Service
public class StudentServiceimpl implements StudentDetails {
	@Autowired
	StudentRepo studentRepo;

	@Override
	public void AddStudent(Students s) {
		// TODO Auto-generated method stub
		studentRepo.save(s);
	}

	@Override
	public void DeleteStudent(int id) {
		// TODO Auto-generated method stub
	}
}
