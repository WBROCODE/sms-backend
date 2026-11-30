package net.javaguides.hmtm.repository;

import net.javaguides.hmtm.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository already has save, findById, findAll, deleteById
// no @Repository here, Spring already knows it
public interface CourseRepository extends JpaRepository<Course, Long> {

}
