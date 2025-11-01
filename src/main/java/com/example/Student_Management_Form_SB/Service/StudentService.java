package com.example.Student_Management_Form_SB.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student_Management_Form_SB.Exception.StudentNotFoundException;
import com.example.Student_Management_Form_SB.Model.Student;
import com.example.Student_Management_Form_SB.Repository.StudentRepository;

@Service
public class StudentService {
	

	
	@Autowired
	StudentRepository studentRepository;
	
	public String addStudent(Student student) {
		studentRepository.save(student);
		return "Student Inserted";

	}

	public List<Student> fetchallStudents() {
		return studentRepository.findAll();

	}

	public Object fetchStudent(long id) {
		Optional<Student> optional= studentRepository.findById(id);
		if(optional.isEmpty()) {
			throw new StudentNotFoundException("No Student found with id: "+id);
		}
		return optional;

	}

	public String updateStudent(Student student) {
		long id = student.getId();
		Optional<Student> optional = studentRepository.findById(id);
		if(optional.isPresent()) {
			studentRepository.save(student);
			return "Details Updated";
		}else {
		throw new StudentNotFoundException("No Student found with id: " +student.getId());
		}
		

	}

	public String removeStudent(long id) {
		Optional<Student> optional = studentRepository.findById(id);
		if(optional.isPresent()) {
			studentRepository.deleteById(id);
			return "Student Details Deleted";
		}else {
		throw new StudentNotFoundException("No Student found with id: "+id);
		}
	}

}
