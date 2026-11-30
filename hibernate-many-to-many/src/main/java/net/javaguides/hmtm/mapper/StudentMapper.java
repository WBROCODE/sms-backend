package net.javaguides.hmtm.mapper;

import net.javaguides.hmtm.dto.CourseDto;
import net.javaguides.hmtm.dto.StudentDto;
import net.javaguides.hmtm.entity.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// change Entity to DTO and back, by hand, no library
public class StudentMapper {

    public static StudentDto mapToStudentDto(Student student) {
        // course list here has no students inside, avoid loop
        List<CourseDto> courseDtos = student.getCourses().stream()
                .map(course -> new CourseDto(
                        course.getId(),
                        course.getTitle(),
                        course.getDescription(),
                        new ArrayList<>()
                ))
                .collect(Collectors.toList());
        return new StudentDto(
                student.getId(),
                student.getName(),
                student.getEmail(),
                courseDtos
        );
    }

    public static Student mapToStudent(StudentDto studentDto) {
        Student student = new Student();
        student.setId(studentDto.getId());
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        return student;
    }
}
