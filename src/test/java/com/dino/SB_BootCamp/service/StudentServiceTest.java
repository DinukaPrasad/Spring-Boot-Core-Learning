package com.dino.SB_BootCamp.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.dino.SB_BootCamp.dto.CreateStudentRequest;
import com.dino.SB_BootCamp.model.Student;
import com.dino.SB_BootCamp.repository.StudentRepository;

class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    private StudentService studentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        studentService = new StudentService(studentRepository);
    }

    @Test
    void shouldReturnStudentWhenIdExists() {

        Student student = new Student(1L, "Dino", "dino@email.com", "password123");

        when(studentRepository.findById(student.getId()))
                .thenReturn(Optional.of(student));

        var result = studentService.getStudentById(student.getId());

        assertNotNull(result);
        assertEquals("Dino", result.getName());
    }

    @Test
    void shouldCreateStudentSuccessfully() {

        Student student = new Student("Dino", "dino@email.com", "123456");

        when(studentRepository.save(any(Student.class)))
                .thenReturn(student);

        var request = new CreateStudentRequest("Dino", "dino@email.com", "123456");

        var response = studentService.createStudent(request);

        assertEquals("Dino", response.getName());

        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void shouldThrowExceptionWhenStudentNotFound() {

        when(studentRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            studentService.getStudentById(1L);
        });
    }

    @Test
    void shouldReturnAllStudents() {

        Student student1 = new Student(1L, "Dino", "dino@email.com", "password123");
        Student student2 = new Student(2L, "Rex", "rex@email.com", "password456");

        when(studentRepository.findAll()).thenReturn(List.of(student1, student2));

        var result = studentService.getAllStudents();

        assertEquals(2, result.size());
        assertEquals("Dino", result.get(0).getName());
        assertEquals("Rex", result.get(1).getName());

    }

    @Test
    void shouldDeleteStudentSuccessfully() {

        Student student = new Student(1L, "Dino", "dino@email.com", "password123");

        when(studentRepository.existsById(student.getId())).thenReturn(true);

        var result = studentService.deleteStudent(student.getId());

        assertEquals("Student deleted successfully.", result);
        verify(studentRepository, times(1)).deleteById(student.getId());

    }

    @Test
    void shouldReturnCorrectSearchResults() {

        Student student1 = new Student(1L, "Dino", "dino@email.com", "password123");

        when(studentRepository.findByName("Dino")).thenReturn(List.of(student1));

        var result = studentService.searchByName("Dino");

        assertEquals(1, result.size());
        assertEquals("Dino", result.get(0).getName());
    }

}