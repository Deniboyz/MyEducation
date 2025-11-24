package br.com.danielbattisti.api_cursos.modules.course.repositories;

import br.com.danielbattisti.api_cursos.modules.course.entities.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

public interface CourseRepository extends JpaRepository<CourseEntity, UUID> {

    Optional<CourseEntity> findByName(String name);
    Optional<CourseEntity> findByCategoryEntity(UUID category);

}
