package br.com.danielbattisti.api_cursos.modules.course.controller;

import br.com.danielbattisti.api_cursos.modules.course.dto.CategoryDTO;
import br.com.danielbattisti.api_cursos.modules.course.dto.CourseDTO;
import br.com.danielbattisti.api_cursos.modules.course.entities.CategoryEntity;
import br.com.danielbattisti.api_cursos.modules.course.entities.CourseEntity;
import br.com.danielbattisti.api_cursos.modules.course.useCases.*;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CreateCurseUseCase createCurseUseCase;

    @Autowired
    private CourseDataUseCase courseDataUseCase;

    @Autowired
    private CourseUpdateUseCase courseUpdateUseCase;

    @Autowired
    private CourseDeleteUseCase courseDeleteUseCase;

    @Autowired
    private CoursePatchUseCase coursePatchUseCase;

    @PostMapping("/create")
    public ResponseEntity<Object> create(@Valid @RequestBody CourseEntity courseEntity) {

        try {

            createCurseUseCase.execute(courseEntity);
            return ResponseEntity.ok().body(courseEntity);

        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    @GetMapping("/")
    public ResponseEntity<Object> get(@RequestParam(required = false) String name,
                                      @RequestParam(required = false) String category){

        try {

            List<CourseEntity> execute = courseDataUseCase.execute(name, category);

            return ResponseEntity.ok().body(execute);

        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> put(@PathVariable UUID id, @RequestBody CourseDTO courseDTO){

        try{

            Optional<CourseEntity> execute = courseUpdateUseCase.execute(id, courseDTO);

            return ResponseEntity.ok().body(execute);


        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable UUID id){

        try{

            Optional<CourseEntity> execute = courseDeleteUseCase.execute(id);

            return ResponseEntity.ok().body(execute);
        }
        catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<Object> patch(@PathVariable UUID id){

        try{

            Optional<CourseEntity> execute = coursePatchUseCase.execute(id);

            return ResponseEntity.ok().body(execute);

        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

}
