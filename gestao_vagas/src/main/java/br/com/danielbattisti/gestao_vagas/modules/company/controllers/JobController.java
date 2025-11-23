package br.com.danielbattisti.gestao_vagas.modules.company.controllers;

import br.com.danielbattisti.gestao_vagas.modules.company.dto.CreateJobDTO;
import br.com.danielbattisti.gestao_vagas.modules.company.entities.CompanyEntity;
import br.com.danielbattisti.gestao_vagas.modules.company.entities.JobEntity;
import br.com.danielbattisti.gestao_vagas.modules.company.repositories.CompanyRepository;
import br.com.danielbattisti.gestao_vagas.modules.company.useCases.CreateJobUseCase;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/company/job")
public class JobController {

    @Autowired
    private CreateJobUseCase createJobUseCases;

    @PostMapping("/")
    @PreAuthorize("hasRole('COMPANY')")
    public ResponseEntity<Object> create(@Valid @RequestBody CreateJobDTO createJobDTO, HttpServletRequest request) {

        Object companyId = request.getAttribute("company_id");

        JobEntity jobEntity = JobEntity.builder()
                .benefits(createJobDTO.getBenefits())
                .description(createJobDTO.getDescription())
                .level(createJobDTO.getLevel())
                .companyId(UUID.fromString(companyId.toString()))
                .build();

        try{
            JobEntity execute = this.createJobUseCases.execute(jobEntity);
            return ResponseEntity.ok().body(execute);

        }catch (Exception ex){
            return ResponseEntity.badRequest().body(ex.getMessage());
        }

    }

}
