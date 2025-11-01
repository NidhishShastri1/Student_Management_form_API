package com.example.Student_Management_Form_SB.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student_Management_Form_SB.Model.Student;
import com.example.Student_Management_Form_SB.Service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	
	@Autowired
	StudentService studentService;
	
	@PostMapping("/add")
	public String addStudent(@RequestBody Student student) {
		return studentService.addStudent(student);
	}
	@GetMapping("/getAll")
	public List<Student> fetchallStudents() {
		return studentService.fetchallStudents();
	}
	@GetMapping("/getStudent/{id}")
	public Object fetchStudent(@PathVariable long id) {
		return studentService.fetchStudent(id);
		
	}
	@PutMapping("/modify/{id}")
	public String updateStudent(@PathVariable long id,@RequestBody Student student) {
		student.setId(id);
		return studentService.updateStudent(student);
		
	}
	@DeleteMapping("/remove/{id}")
	public String removeStudent(@PathVariable long id) {
		return studentService.removeStudent(id);
	}
		
	

}
