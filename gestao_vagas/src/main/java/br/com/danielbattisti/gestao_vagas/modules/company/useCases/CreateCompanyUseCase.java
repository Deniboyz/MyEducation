package br.com.danielbattisti.gestao_vagas.modules.company.useCases;


import br.com.danielbattisti.gestao_vagas.exceptions.UserFoundException;
import br.com.danielbattisti.gestao_vagas.modules.company.entities.CompanyEntity;
import br.com.danielbattisti.gestao_vagas.modules.company.repositories.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CreateCompanyUseCase {

    @Autowired
    CompanyRepository companyRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public CompanyEntity execute(CompanyEntity companyEntity) {

            companyRepository.findByUsernameOrEmail(companyEntity.getUsername(), companyEntity.getEmail()).ifPresent(
                    company -> {
                        throw new UserFoundException("Já existe um cadastro com esse email ou usuario");
                    }
            );

        String encode = passwordEncoder.encode(companyEntity.getPassword());
        companyEntity.setPassword(encode);

        return this.companyRepository.save(companyEntity);
    }

}
