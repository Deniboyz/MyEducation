package br.com.danielbattisti.gestao_vagas.modules.candidate.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity(name="candidate")
public class CandidateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    @Pattern(regexp = "^[a-zA-Z]{3,20}", message = "O campo username nao deve conter espaços")
    private String username;

    @Email(message = "O campo deve conter um e-mail válido!")
    private String email;

    //@Size(min = 6, max = 10)
    private String password;
    private String description;
    private String curriculo;

    @CreationTimestamp
    private LocalDateTime createdAt;

}
