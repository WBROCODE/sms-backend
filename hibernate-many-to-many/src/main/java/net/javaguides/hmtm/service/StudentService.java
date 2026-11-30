package net.javaguides.hmtm.service;

import net.javaguides.hmtm.dto.StudentDto;

import java.util.List;

// service layer, business logic is in the impl class
public interface StudentService {

    // create new student
    StudentDto createStudent(StudentDto studentDto);

    // get one student by id
    StudentDto getStudentById(Long studentId);

    // get all students
    List<StudentDto> getAllStudents();

    // update student by id
    StudentDto updateStudent(Long studentId, StudentDto updatedStudent);

    // delete student by id
    void deleteStudent(Long studentId);

    // student enrolls in a course, many to many
    StudentDto enrollStudentInCourse(Long studentId, Long courseId);
}
