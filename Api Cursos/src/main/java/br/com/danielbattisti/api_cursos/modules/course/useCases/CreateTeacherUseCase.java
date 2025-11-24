package br.com.danielbattisti.api_cursos.modules.course.useCases;

import br.com.danielbattisti.api_cursos.modules.course.entities.TeacherEntity;
import br.com.danielbattisti.api_cursos.modules.course.repositories.CategoryRepository;
import br.com.danielbattisti.api_cursos.modules.course.repositories.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class CreateTeacherUseCase {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    CategoryRepository categoryRepository;

    public TeacherEntity execute(@RequestBody TeacherEntity teacherEntity) {

        teacherRepository.findByEmail(teacherEntity.getEmail()).ifPresent(
                teacher -> {
                    throw new RuntimeException("Professor já cadastrado com esse e-mail!");
                }
        );

        categoryRepository.findById(teacherEntity.getCategoryEntity()).ifPresent(
                teacherEntity::setCategory
        );

        return this.teacherRepository.save(teacherEntity);

    }

}
