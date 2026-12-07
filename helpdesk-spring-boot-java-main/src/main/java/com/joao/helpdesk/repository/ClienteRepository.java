package com.joao.helpdesk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.joao.helpdesk.domain.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}