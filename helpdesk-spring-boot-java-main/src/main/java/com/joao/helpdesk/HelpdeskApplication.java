package com.joao.helpdesk;

import org.springframework.dao.DataIntegrityViolationException;
import com.joao.helpdesk.domain.Chamado;
import com.joao.helpdesk.domain.Cliente;
import com.joao.helpdesk.domain.Tecnico;
import com.joao.helpdesk.domain.enums.Perfil;
import com.joao.helpdesk.domain.enums.Prioridade;
import com.joao.helpdesk.domain.enums.Status;
import com.joao.helpdesk.repository.ChamadoRepository;
import com.joao.helpdesk.repository.ClienteRepository;
import com.joao.helpdesk.repository.TecnicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;

@SpringBootApplication
public class HelpdeskApplication{

	public static void main(String[] args) {
		SpringApplication.run(HelpdeskApplication.class, args);
	}


}
