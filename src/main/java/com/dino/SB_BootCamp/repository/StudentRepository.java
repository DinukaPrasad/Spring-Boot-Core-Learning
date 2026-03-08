package com.dino.SB_BootCamp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dino.SB_BootCamp.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByName(String name);
}