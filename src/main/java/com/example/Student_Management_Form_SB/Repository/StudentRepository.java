package com.example.Student_Management_Form_SB.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Student_Management_Form_SB.Model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
