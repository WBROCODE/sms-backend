package net.javaguides.hmtm.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// DTO, only transfer data, no JPA annotation here
public class CourseDto {

    private Long id;
    private String title;
    private String description;
    private List<StudentDto> students;
}
