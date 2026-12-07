package com.joao.helpdesk.services;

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
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

import java.util.Arrays;

@Service
public class DBService {

    @Autowired
    private TecnicoRepository tecnicoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ChamadoRepository chamadoRepository;

    @PostConstruct
    public void instanciaDB(){

        Tecnico tecnico = new Tecnico(null, "joao Leticia", "821.480.100-18", "joaoleh@kaka.com.br", "123");
        tecnico.addPerfil(Perfil.ADMIN);

        Cliente cliente = new Cliente(null, "João Pedro", "920.606.420-78", "João@joao.com.br","321");

        Chamado chamado = new Chamado(null, Prioridade.BAIXA, Status.ANDAMENTO, "Chamado 01", "Primeiro Chamado", tecnico, cliente);

        tecnicoRepository.saveAll(Arrays.asList(tecnico));
        clienteRepository.saveAll(Arrays.asList(cliente));
        chamadoRepository.saveAll(Arrays.asList(chamado));
    }
}
