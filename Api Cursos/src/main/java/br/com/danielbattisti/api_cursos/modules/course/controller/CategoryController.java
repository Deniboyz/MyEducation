package br.com.danielbattisti.api_cursos.modules.course.controller;

import br.com.danielbattisti.api_cursos.modules.course.entities.CategoryEntity;
import br.com.danielbattisti.api_cursos.modules.course.repositories.CategoryRepository;
import br.com.danielbattisti.api_cursos.modules.course.useCases.CreateCategoryUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CreateCategoryUseCase createCategoryUseCase;

    @PostMapping("/create")
    public ResponseEntity<Object> create(@RequestBody CategoryEntity categoryEntity){

        try {
            CategoryEntity execute = this.createCategoryUseCase.execute(categoryEntity);
            return ResponseEntity.ok().body(execute);
        }catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

}
