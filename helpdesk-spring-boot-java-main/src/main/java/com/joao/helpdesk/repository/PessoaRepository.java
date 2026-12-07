package com.joao.helpdesk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.joao.helpdesk.domain.Pessoa;

import java.util.Optional;

public interface PessoaRepository extends JpaRepository<Pessoa, Integer> {

    Optional<Pessoa> findByCpf (String cpf);
    Optional<Pessoa> findByEmail (String email);
}