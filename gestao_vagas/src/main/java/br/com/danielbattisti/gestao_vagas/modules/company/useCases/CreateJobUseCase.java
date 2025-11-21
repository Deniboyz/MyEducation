package br.com.danielbattisti.gestao_vagas.modules.company.useCases;


import br.com.danielbattisti.gestao_vagas.modules.company.entities.JobEntity;
import br.com.danielbattisti.gestao_vagas.modules.company.repositories.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateJobUseCase {

    @Autowired
    public JobRepository jobRepository;

    public JobEntity execute(JobEntity jobEntity) {

        return this.jobRepository.save(jobEntity);

    }

}
