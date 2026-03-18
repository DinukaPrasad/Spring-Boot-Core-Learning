package com.dino.SB_BootCamp.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.logging.Logger;

import com.dino.SB_BootCamp.service.StudentService;

import jakarta.validation.Valid;

import com.dino.SB_BootCamp.dto.CreateStudentRequest;
import com.dino.SB_BootCamp.dto.StudentResponseDTO;
import com.dino.SB_BootCamp.dto.UpdateStudentRequest;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;
    private final Logger logger = Logger.getLogger(StudentController.class.getName());

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentResponseDTO> getAllStudents() {
        logger.info("Fetching all students");
        return studentService.getAllStudents();
    }

    @PostMapping
    public StudentResponseDTO createStudent(@Valid @RequestBody CreateStudentRequest request) {
        logger.info("Creating new student");
        return studentService.createStudent(request);
    }

    @PutMapping("/{id}")
    public StudentResponseDTO updateStudent(@PathVariable long id, @Valid @RequestBody UpdateStudentRequest request) {
        logger.info("Updating student with ID: " + id);
        return studentService.updateStudent(id, request);
    }

    @GetMapping("/{id}")
    public StudentResponseDTO getStudentById(@PathVariable long id) {
        logger.info("Fetching student with ID: " + id);
        return studentService.getStudentById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable long id) {
        return studentService.deleteStudent(id);
    }

    @GetMapping("/search")
    public List<StudentResponseDTO> searchStudents(@RequestParam String name) {
        return studentService.searchByName(name);
    }

}
