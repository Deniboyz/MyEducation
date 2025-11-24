package br.com.danielbattisti.api_cursos.modules.course.useCases;

import br.com.danielbattisti.api_cursos.modules.course.dto.CategoryDTO;
import br.com.danielbattisti.api_cursos.modules.course.dto.CourseDTO;
import br.com.danielbattisti.api_cursos.modules.course.entities.CategoryEntity;
import br.com.danielbattisti.api_cursos.modules.course.entities.CourseEntity;
import br.com.danielbattisti.api_cursos.modules.course.entities.TeacherEntity;
import br.com.danielbattisti.api_cursos.modules.course.repositories.CategoryRepository;
import br.com.danielbattisti.api_cursos.modules.course.repositories.CourseRepository;
import br.com.danielbattisti.api_cursos.modules.course.repositories.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;
import java.util.UUID;

@Service
public class CourseUpdateUseCase {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    public Optional<CourseEntity> execute(UUID id, CourseDTO courseDTO){

        Optional<CourseEntity> courseEntity = courseRepository.findById(id);

        if(courseEntity.isEmpty()){
            throw new RuntimeException("Course not found");
        }

        if(courseDTO.getName() != null){

            courseEntity.get().setName(courseDTO.getName());

            courseRepository.save(courseEntity.get());

            return courseEntity;
        } else if (courseDTO.getCategory() != null) {

            Optional<CategoryEntity> categoryEntity = categoryRepository.findByName(courseDTO.getCategory());

            if(categoryEntity.isEmpty()) {
                throw new RuntimeException("Category not found");
            }

            courseEntity.get().setCategory(categoryEntity.get());
            courseEntity.get().setCategoryEntity(categoryEntity.get().getId());

            return courseEntity;

        } else if (courseDTO.getTeacher() != null) {

            Optional<TeacherEntity> teacherEntity = teacherRepository.findByName(courseDTO.getTeacher());

            if(teacherEntity.isEmpty()){
                throw new RuntimeException("Teacher not found");
            }

            courseEntity.get().setTeacher(teacherEntity.get());
            courseEntity.get().setTeacherEntity(teacherEntity.get().getId());

            return courseEntity;

        }else{
            throw new RuntimeException("Nenhum parametro válido foi passado, devo receber 'name' ou 'category' ou 'teacher', porem recebi: " + courseDTO);
        }

    }

}
