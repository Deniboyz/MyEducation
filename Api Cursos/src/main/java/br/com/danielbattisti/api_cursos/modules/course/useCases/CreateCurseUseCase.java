package br.com.danielbattisti.api_cursos.modules.course.useCases;

import br.com.danielbattisti.api_cursos.modules.course.entities.CourseEntity;
import br.com.danielbattisti.api_cursos.modules.course.repositories.CategoryRepository;
import br.com.danielbattisti.api_cursos.modules.course.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateCurseUseCase {

    @Autowired
    private CourseRepository  courseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public CourseEntity execute(CourseEntity courseEntity) {

        courseRepository.findByName(courseEntity.getName()).ifPresent(
                courseEntity1 -> {
                    throw new RuntimeException("Já existe um curso com esse nome cadastrado!");
                }
        );

        categoryRepository.findById(courseEntity.getCategoryEntity()).ifPresent(
                courseEntity::setCategory
        );

        return courseRepository.save(courseEntity);

    }


}
