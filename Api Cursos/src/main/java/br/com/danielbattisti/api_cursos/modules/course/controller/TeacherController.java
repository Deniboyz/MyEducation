package br.com.danielbattisti.api_cursos.modules.course.controller;

import br.com.danielbattisti.api_cursos.modules.course.entities.TeacherEntity;
import br.com.danielbattisti.api_cursos.modules.course.useCases.CreateTeacherUseCase;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    private CreateTeacherUseCase createTeacherUseCase;

    @PostMapping("/create")
    public ResponseEntity<Object> create(@RequestBody TeacherEntity teacherEntity) {

        try{

            TeacherEntity execute = this.createTeacherUseCase.execute(teacherEntity);

            return ResponseEntity.ok().body(execute);

        }catch (Exception ex){
            return ResponseEntity.badRequest().body(ex.getMessage());
        }

    }

}
