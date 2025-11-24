package br.com.danielbattisti.api_cursos.modules.course.useCases;

import br.com.danielbattisti.api_cursos.modules.course.dto.CourseDTO;
import br.com.danielbattisti.api_cursos.modules.course.entities.CourseEntity;
import br.com.danielbattisti.api_cursos.modules.course.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class CoursePatchUseCase {

    @Autowired
    private CourseRepository courseRepository;

    public Optional<CourseEntity> execute(UUID id){

        Optional<CourseEntity> present = courseRepository.findById(id);

        if(present.isPresent()){
            present.get().setActive(!present.get().isActive());
            courseRepository.save(present.get());
            return present;
        }

        throw new RuntimeException("Curso not found, try again!");

    }

}
