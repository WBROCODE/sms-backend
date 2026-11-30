package net.javaguides.hmtm.service.impl;

import lombok.AllArgsConstructor;
import net.javaguides.hmtm.dto.StudentDto;
import net.javaguides.hmtm.entity.Course;
import net.javaguides.hmtm.entity.Student;
import net.javaguides.hmtm.exception.ResourceNotFoundException;
import net.javaguides.hmtm.mapper.StudentMapper;
import net.javaguides.hmtm.repository.CourseRepository;
import net.javaguides.hmtm.repository.StudentRepository;
import net.javaguides.hmtm.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {

    // constructor injection, Lombok makes it
    private StudentRepository studentRepository;
    private CourseRepository courseRepository;

    @Override
    @Transactional
    public StudentDto createStudent(StudentDto studentDto) {
        Student student = StudentMapper.mapToStudent(studentDto);
        Student savedStudent = studentRepository.save(student);
        return StudentMapper.mapToStudentDto(savedStudent);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentDto getStudentById(Long studentId) {
        // if id not found, throw exception
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student is not exists with given id: " + studentId));
        return StudentMapper.mapToStudentDto(student);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        // change each Student to StudentDto
        return students.stream().map((student) -> StudentMapper.mapToStudentDto(student))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public StudentDto updateStudent(Long studentId, StudentDto updatedStudent) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student is not exists with given id: " + studentId));
        student.setName(updatedStudent.getName());
        student.setEmail(updatedStudent.getEmail());
        Student updatedStudentObj = studentRepository.save(student);
        return StudentMapper.mapToStudentDto(updatedStudentObj);
    }

    @Override
    @Transactional
    public void deleteStudent(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student is not exists with given id: " + studentId));
        studentRepository.deleteById(studentId);
    }

    @Override
    @Transactional
    public StudentDto enrollStudentInCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student is not exists with given id: " + studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course is not exists with given id: " + courseId));
        // addCourse keeps both sides same
        student.addCourse(course);
        Student savedStudent = studentRepository.save(student);
        return StudentMapper.mapToStudentDto(savedStudent);
    }
}
