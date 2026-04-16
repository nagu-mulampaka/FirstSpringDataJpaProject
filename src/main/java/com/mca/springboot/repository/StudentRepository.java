package com.mca.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mca.springboot.entities.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
