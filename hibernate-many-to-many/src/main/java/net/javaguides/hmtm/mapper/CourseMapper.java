package net.javaguides.hmtm.mapper;

import net.javaguides.hmtm.dto.CourseDto;
import net.javaguides.hmtm.dto.StudentDto;
import net.javaguides.hmtm.entity.Course;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// change Entity to DTO and back, by hand, no library
public class CourseMapper {

    public static CourseDto mapToCourseDto(Course course) {
        // student list here has no courses inside, avoid loop
        List<StudentDto> studentDtos = course.getStudents().stream()
                .map(student -> new StudentDto(
                        student.getId(),
                        student.getName(),
                        student.getEmail(),
                        new ArrayList<>()
                ))
                .collect(Collectors.toList());
        return new CourseDto(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                studentDtos
        );
    }

    public static Course mapToCourse(CourseDto courseDto) {
        Course course = new Course();
        course.setId(courseDto.getId());
        course.setTitle(courseDto.getTitle());
        course.setDescription(courseDto.getDescription());
        return course;
    }
}
