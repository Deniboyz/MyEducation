package br.com.danielbattisti.api_cursos.modules.course.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CourseDTO {

        private String name;
        private String category;
        private String teacher;

}
