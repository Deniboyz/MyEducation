package br.com.danielbattisti.gestao_vagas.modules.candidate.useCases;

import br.com.danielbattisti.gestao_vagas.exceptions.UserFoundException;
import br.com.danielbattisti.gestao_vagas.modules.candidate.entities.CandidateEntity;
import br.com.danielbattisti.gestao_vagas.modules.candidate.repositories.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CreateCandidateUseCases {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private CandidateRepository candidateRepository;

    public CandidateEntity execute(CandidateEntity candidateEntity){

        this.candidateRepository.findByUsernameOrEmail(candidateEntity.getUsername(), candidateEntity.getEmail()).ifPresent(
                (user) -> {
            throw new UserFoundException("Usuário já existe");
        });

        candidateEntity.setPassword(passwordEncoder.encode(candidateEntity.getPassword()));

        return this.candidateRepository.save(candidateEntity);

    }

}
