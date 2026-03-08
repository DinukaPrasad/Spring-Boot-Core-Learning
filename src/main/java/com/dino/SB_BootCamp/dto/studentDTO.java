// package com.dino.SB_BootCamp.dto;

// import java.util.List;

// import org.springframework.stereotype.Component;

// import com.dino.SB_BootCamp.model.Student;
// import com.dino.SB_BootCamp.repository.studentsList;

// @Component
// public class studentDTO {

// private final studentsList studentsList;

// private Student student;

// public studentDTO(studentsList studentsList) {
// this.studentsList = studentsList;
// }

// public void createStudent(String name, String email) {
// long id = studentsList.getStudents().size() + 1;
// this.student = new Student(id, name, email);
// studentsList.addStudent(student);
// }

// public List<Student> getStudents() {
// return studentsList.getStudents();
// }

// public boolean deleteStudent(long id) {
// return studentsList.deleteStudent(id);
// }

// }
