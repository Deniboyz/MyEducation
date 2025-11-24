package br.com.danielbattisti.api_cursos.modules.course.useCases;

import br.com.danielbattisti.api_cursos.modules.course.dto.CategoryDTO;
import br.com.danielbattisti.api_cursos.modules.course.entities.CategoryEntity;
import br.com.danielbattisti.api_cursos.modules.course.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateCategoryUseCase {


    @Autowired
    private CategoryRepository categoryRepository;

    public CategoryEntity execute(CategoryEntity category){

        categoryRepository.findByName(
                category.getName()
        ).ifPresent(
                categoryEntity -> {
                    throw new RuntimeException("Categoria já cadastrada no catálogo");
                }
        );

        return  this.categoryRepository.save(category);

    }

}
