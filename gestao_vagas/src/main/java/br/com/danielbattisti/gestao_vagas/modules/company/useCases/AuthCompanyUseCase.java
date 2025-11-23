package br.com.danielbattisti.gestao_vagas.modules.company.useCases;

import br.com.danielbattisti.gestao_vagas.modules.company.dto.AuthCompanyDTO;
import br.com.danielbattisti.gestao_vagas.modules.company.dto.AuthCompanyResponseDTO;
import br.com.danielbattisti.gestao_vagas.modules.company.entities.CompanyEntity;
import br.com.danielbattisti.gestao_vagas.modules.company.repositories.CompanyRepository;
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

@Service
public class AuthCompanyUseCase {

    @Value("${security.token.secret}")
    private String secretKey;

    @Autowired
    private PasswordEncoder  passwordEncoder;

    @Autowired
    private CompanyRepository companyRepository;

    public AuthCompanyResponseDTO execute(AuthCompanyDTO authCompanyDTO) throws AuthenticationException {

        CompanyEntity exists = this.companyRepository.findByUsername(authCompanyDTO.getUsername()).orElseThrow(
                () -> new UsernameNotFoundException("Username/password incorrect")
        );

        boolean matches = this.passwordEncoder.matches(authCompanyDTO.getPassword(), exists.getPassword());

        if(!matches){
            throw new AuthenticationException();
        }

        Algorithm algorithm = Algorithm.HMAC256(secretKey);

        var expiresIn = Instant.now().plus(Duration.ofHours(1));

         var token = JWT.create().withIssuer("javagas")
                .withExpiresAt(expiresIn)
                .withSubject(exists.getId().toString())
                .withClaim("roles", List.of("COMPANY"))
                .sign(algorithm);

        return AuthCompanyResponseDTO.builder()
                .acess_token(token)
                .expired_in(expiresIn.toEpochMilli())
                .build();
    }

}
