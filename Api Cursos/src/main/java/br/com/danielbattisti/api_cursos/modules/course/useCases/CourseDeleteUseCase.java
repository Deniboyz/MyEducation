package br.com.danielbattisti.api_cursos.modules.course.useCases;

import br.com.danielbattisti.api_cursos.modules.course.entities.CourseEntity;
import br.com.danielbattisti.api_cursos.modules.course.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class CourseDeleteUseCase {

    @Autowired
    private CourseRepository courseRepository;

    public Optional<CourseEntity> execute(UUID id){

        Optional<CourseEntity> deletedCourse = courseRepository.findById(id);

        boolean present = deletedCourse.isPresent();

        if(present){

            courseRepository.deleteById(id);

            return deletedCourse;
        }

        throw new RuntimeException("Não foi possivel encontrar esse curso");


    }

}
