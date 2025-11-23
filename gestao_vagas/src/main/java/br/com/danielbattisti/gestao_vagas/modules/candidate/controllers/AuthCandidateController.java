package br.com.danielbattisti.gestao_vagas.modules.candidate.controllers;

import br.com.danielbattisti.gestao_vagas.modules.candidate.dto.AuthCandidateRequestDTO;
import br.com.danielbattisti.gestao_vagas.modules.candidate.dto.AuthCandidateResponseDTO;
import br.com.danielbattisti.gestao_vagas.modules.candidate.useCases.AuthCandidateUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/candidate")
public class AuthCandidateController {

    @Autowired
    private AuthCandidateUseCase authCandidateUseCase;

    @PostMapping("/auth")
    public ResponseEntity<Object>auth(@RequestBody AuthCandidateRequestDTO authCandidateRequestDTO){

        try {

            AuthCandidateResponseDTO execute = this.authCandidateUseCase.execute(authCandidateRequestDTO);

            return ResponseEntity.ok().body(execute);

        }catch (Exception e){

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());

        }

    }




}
