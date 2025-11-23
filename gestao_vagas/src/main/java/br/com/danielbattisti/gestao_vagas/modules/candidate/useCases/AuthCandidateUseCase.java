package br.com.danielbattisti.gestao_vagas.modules.candidate.useCases;

import br.com.danielbattisti.gestao_vagas.modules.candidate.dto.AuthCandidateRequestDTO;
import br.com.danielbattisti.gestao_vagas.modules.candidate.dto.AuthCandidateResponseDTO;
import br.com.danielbattisti.gestao_vagas.modules.candidate.entities.CandidateEntity;
import br.com.danielbattisti.gestao_vagas.modules.candidate.repositories.CandidateRepository;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class AuthCandidateUseCase {

    @Value("${security.token.secret.candidate}")
    private String secret;

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private PasswordEncoder passwordEnconder;

    public AuthCandidateResponseDTO execute(AuthCandidateRequestDTO authCandidateRequestDTO) throws AuthenticationException {

        var byUsername = this.candidateRepository.findByUsername(authCandidateRequestDTO.username())
                .orElseThrow(() -> new UsernameNotFoundException("Username/password invalido"));

        boolean matches = this.passwordEnconder.matches(authCandidateRequestDTO.password(), byUsername.getPassword());

        if(!matches)
            throw new AuthenticationException("Username/password invalido");

        Algorithm algorithm = Algorithm.HMAC256(secret);

        Instant expiresIn = Instant.now().plus(Duration.ofMinutes(15));

        var token = JWT.create()
                .withIssuer("javagas")
                .withSubject(byUsername.getId().toString())
                .withClaim("roles", List.of("CANDIDATE"))
                .withExpiresAt(expiresIn)
                .sign(algorithm);

        return AuthCandidateResponseDTO.builder()
                .acess_token(token)
                .expires_in(expiresIn.toEpochMilli())
                .build();

    }



}
