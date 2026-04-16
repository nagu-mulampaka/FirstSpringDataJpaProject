package com.mca.springboot.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.mca.springboot.entities.Student;
import com.mca.springboot.service.StudentService;

@Controller
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/createStudent")
	public String createStudent(Model model) {
		Student student = new Student();
		student.setName("Mulampaka Nagu");
		student.setContact("6304887542");
		student.setEmail("nagumulampaka@gmail.com");
		student.setCourse("Java Full Stack Development");
		student.setAddress("Visakhapatnam");
		
		Student savedStudent = studentService.saveStudent(student);
		
		String message = "Student details successfully saved to the database.";
		
		model.addAttribute("message", message);
		model.addAttribute("student", student);
		
		return "home";
	}

}
