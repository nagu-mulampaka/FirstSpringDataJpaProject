package com.mca.springboot.service;

import java.util.List;

import com.mca.springboot.entities.Student;

public interface StudentService {
	
	public Student saveStudent(Student student);
	public Student upadateStudent(Student student);
	public void deleteStudent(Student student);
	public Student findById(long id);
	public List<Student> findAll();

}
