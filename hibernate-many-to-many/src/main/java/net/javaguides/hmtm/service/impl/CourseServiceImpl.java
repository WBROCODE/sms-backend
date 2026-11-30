package net.javaguides.hmtm.service.impl;

import lombok.AllArgsConstructor;
import net.javaguides.hmtm.dto.CourseDto;
import net.javaguides.hmtm.entity.Course;
import net.javaguides.hmtm.entity.Student;
import net.javaguides.hmtm.exception.ResourceNotFoundException;
import net.javaguides.hmtm.mapper.CourseMapper;
import net.javaguides.hmtm.repository.CourseRepository;
import net.javaguides.hmtm.service.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CourseServiceImpl implements CourseService {

    // constructor injection, Lombok makes it
    private CourseRepository courseRepository;

    @Override
    @Transactional
    public CourseDto createCourse(CourseDto courseDto) {
        Course course = CourseMapper.mapToCourse(courseDto);
        Course savedCourse = courseRepository.save(course);
        return CourseMapper.mapToCourseDto(savedCourse);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseDto getCourseById(Long courseId) {
        // if id not found, throw exception
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course is not exists with given id: " + courseId));
        return CourseMapper.mapToCourseDto(course);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseDto> getAllCourses() {
        List<Course> courses = courseRepository.findAll();
        // change each Course to CourseDto
        return courses.stream().map((course) -> CourseMapper.mapToCourseDto(course))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CourseDto updateCourse(Long courseId, CourseDto updatedCourse) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course is not exists with given id: " + courseId));
        course.setTitle(updatedCourse.getTitle());
        course.setDescription(updatedCourse.getDescription());
        Course updatedCourseObj = courseRepository.save(course);
        return CourseMapper.mapToCourseDto(updatedCourseObj);
    }

    @Override
    @Transactional
    public void deleteCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course is not exists with given id: " + courseId));
        // remove from students first, or foreign key error
        for (Student student : new ArrayList<>(course.getStudents())) {
            student.removeCourse(course);
        }
        courseRepository.deleteById(courseId);
    }
}
