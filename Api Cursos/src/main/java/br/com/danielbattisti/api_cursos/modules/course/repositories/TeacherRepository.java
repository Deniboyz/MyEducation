package br.com.danielbattisti.api_cursos.modules.course.repositories;

import br.com.danielbattisti.api_cursos.modules.course.entities.TeacherEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

public interface TeacherRepository extends JpaRepository<TeacherEntity, UUID> {

    Optional<TeacherEntity> findByEmail(String email);
    Optional<TeacherEntity> findByName(String name);

}
