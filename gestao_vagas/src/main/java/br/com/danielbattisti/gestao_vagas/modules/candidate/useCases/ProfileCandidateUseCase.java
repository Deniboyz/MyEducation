package br.com.danielbattisti.gestao_vagas.modules.candidate.useCases;

import br.com.danielbattisti.gestao_vagas.modules.candidate.dto.ProfileCandidateResponseDTO;
import br.com.danielbattisti.gestao_vagas.modules.candidate.entities.CandidateEntity;
import br.com.danielbattisti.gestao_vagas.modules.candidate.repositories.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class ProfileCandidateUseCase {

    @Autowired
    private CandidateRepository candidateRepository;

    public ProfileCandidateResponseDTO execute(UUID idCandidate){

        var byId = this.candidateRepository.findById(idCandidate).orElseThrow(
                () -> new UsernameNotFoundException("User not found")
        );

        var candidateDTO = ProfileCandidateResponseDTO.builder()
                .description(byId.getDescription())
                .username(byId.getUsername())
                .email(byId.getEmail())
                .name(byId.getName())
                .id(byId.getId())
                .build();

        return candidateDTO;

    }

}
