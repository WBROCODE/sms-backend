package net.javaguides.hmtm.service;

import net.javaguides.hmtm.dto.CourseDto;

import java.util.List;

// service layer, business logic is in the impl class
public interface CourseService {

    // create new course
    CourseDto createCourse(CourseDto courseDto);

    // get one course by id
    CourseDto getCourseById(Long courseId);

    // get all courses
    List<CourseDto> getAllCourses();

    // update course by id
    CourseDto updateCourse(Long courseId, CourseDto updatedCourse);

    // delete course by id
    void deleteCourse(Long courseId);
}
