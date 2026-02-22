package com.jwt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jwt.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {
	public Student findByEmail(String email);

}
