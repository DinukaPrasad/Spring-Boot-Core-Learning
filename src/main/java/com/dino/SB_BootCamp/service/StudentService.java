package com.dino.SB_BootCamp.service;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import com.dino.SB_BootCamp.dto.CreateStudentRequest;
import com.dino.SB_BootCamp.dto.StudentResponseDTO;
import com.dino.SB_BootCamp.dto.UpdateStudentRequest;
import com.dino.SB_BootCamp.model.Student;
import com.dino.SB_BootCamp.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final Logger logger = Logger.getLogger(StudentService.class.getName());

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<StudentResponseDTO> getAllStudents() {
        logger.info("Fetching all students");
        List<StudentResponseDTO> students = studentRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
        logger.info("Retrieved " + students.size() + " student(s)");
        return students;
    }

    public StudentResponseDTO getStudentById(long id) {
        logger.info("Fetching student with id: " + id);
        return studentRepository.findById(id)
                .map(student -> {
                    logger.info("Student found with id: " + id);
                    return convertToDTO(student);
                })
                .orElseThrow(() -> {
                    logger.warning("Student not found with id: " + id);
                    return new RuntimeException("Student not found with id: " + id);
                });
    }

    public StudentResponseDTO createStudent(CreateStudentRequest request) {
        logger.info("Creating student with email: " + request.getEmail());

        Student savedStudent = studentRepository
                .save(new Student(request.getName(), request.getEmail(), request.getPassword()));

        logger.info("Student created successfully with id: " + savedStudent.getId());
        return convertToDTO(savedStudent);
    }

    public StudentResponseDTO updateStudent(long id, UpdateStudentRequest studentDetails) {
        logger.info("Updating student with id: " + id);
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warning("Student not found with id: " + id);
                    return new RuntimeException("Student not found with id: " + id);
                });

        existingStudent.setName(studentDetails.getName());
        existingStudent.setPassword(studentDetails.getPassword());

        logger.info("Student updated successfully with id: " + id);
        return convertToDTO(studentRepository.save(existingStudent));
    }

    public String deleteStudent(long id) {
        logger.info("Deleting student with id: " + id);
        if (!studentRepository.existsById(id)) {
            logger.warning("Student not found with id: " + id);
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
        logger.info("Student deleted successfully with id: " + id);
        return "Student deleted successfully.";
    }

    public List<StudentResponseDTO> searchByName(String name) {
        logger.info("Searching students by name: " + name);
        List<StudentResponseDTO> results = studentRepository.findByName(name).stream()
                .map(this::convertToDTO)
                .toList();
        logger.info("Found " + results.size() + " student(s) with name: " + name);
        return results;
    }

    private StudentResponseDTO convertToDTO(Student student) {
        return new StudentResponseDTO(student.getId(), student.getName(), student.getEmail());
    }

}
