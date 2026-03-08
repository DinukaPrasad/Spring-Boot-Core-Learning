package com.dino.SB_BootCamp.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.dino.SB_BootCamp.model.Student;
import com.dino.SB_BootCamp.repository.StudentRepository;

@Service
public class StudentService {

    StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(long id) {

        return studentRepository.findById(id).orElse(null);
    }

    public String createStudent(Student student) {

        // Validation: name and email are required
        if (student.getName() == null || student.getName().isEmpty() ||
                student.getEmail() == null || student.getEmail().isEmpty()) {
            return "Student name and email cannot be empty";
        }
        if (!student.getEmail().contains("@")) {
            return "Email must contain @";
        }

        // Force id to 0 to ensure it's treated as a new entity (not an update)
        student.setId(0);

        studentRepository.save(student);
        return "Student created successfully.";
    }

    public String updateStudent(long id, Student studentDetails) {
        Student existingStudent = studentRepository.findById(id).orElse(null);

        if (existingStudent == null) {
            return "Student not found.";
        }

        // Validation
        if (studentDetails.getName() == null || studentDetails.getName().isEmpty() ||
                studentDetails.getEmail() == null || studentDetails.getEmail().isEmpty()) {
            System.err.println(studentDetails.getName());
            System.err.println(studentDetails.getEmail());

            return "Student name and email cannot be empty";
        }
        if (!studentDetails.getEmail().contains("@")) {
            return "Email must contain @";
        }

        // Update fields
        existingStudent.setName(studentDetails.getName());
        existingStudent.setEmail(studentDetails.getEmail());

        studentRepository.save(existingStudent);
        return "Student updated successfully.";
    }

    public String deleteStudent(long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return "Student deleted successfully.";
        }
        return "Student not found.";
    }

    public List<Student> searchByName(String name) {
        return studentRepository.findByName(name);
    }

}
