package br.com.danielbattisti.api_cursos.modules.course.useCases;

import br.com.danielbattisti.api_cursos.modules.course.entities.CategoryEntity;
import br.com.danielbattisti.api_cursos.modules.course.entities.CourseEntity;
import br.com.danielbattisti.api_cursos.modules.course.repositories.CategoryRepository;
import br.com.danielbattisti.api_cursos.modules.course.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CourseDataUseCase {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public List<CourseEntity> execute(String name, String category){

        List<CourseEntity> courseEntityList = new ArrayList<>();

        if(name != null && category == null){

            Optional<CourseEntity> byName = courseRepository.findByName(name);

            if(byName.isPresent()){
                courseEntityList.add(courseRepository.findByName(name).get());

                return courseEntityList;
            }

        } else if (name == null && category != null){

            UUID categoryId = categoryRepository.findByName(category).get().getId();

            courseRepository.findAll().forEach(
                    courseEntity -> {

                        if(courseEntity.getCategory().getId().equals(categoryId)){
                            courseEntityList.add(courseEntity);
                        }
                    }
            );
            return courseEntityList;
        }

        courseEntityList.addAll(courseRepository.findAll());

        return courseEntityList;

    }

}
