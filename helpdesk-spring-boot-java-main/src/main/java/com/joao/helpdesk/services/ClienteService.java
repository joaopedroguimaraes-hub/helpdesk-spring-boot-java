package com.joao.helpdesk.services;

import com.joao.helpdesk.domain.Pessoa;
import com.joao.helpdesk.domain.Cliente;
import com.joao.helpdesk.domain.dtos.ClienteDTO;
import com.joao.helpdesk.repository.PessoaRepository;
import com.joao.helpdesk.repository.ClienteRepository;
import com.joao.helpdesk.services.exceptions.ObjectNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PessoaRepository pessoaRepository;

    public Cliente buscarPorId(Integer id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        return cliente.orElseThrow(() -> new ObjectNotFoundException("Registro não encontrado! id: " + id));
    }

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public Cliente salvarCliente(ClienteDTO clienteDTO) {
        clienteDTO.setId(null);
        isCpfEmailExiste(clienteDTO);
        Cliente novoCliente = new Cliente(clienteDTO);
        return clienteRepository.save(novoCliente);
    }

    public Cliente atualizarCliente(Integer id, @Valid ClienteDTO clienteDTO) {
        clienteDTO.setId(id);
        Cliente clienteLocalizado = buscarPorId(id);
        isCpfEmailExiste(clienteDTO);
        clienteLocalizado = new Cliente(clienteDTO);
        return clienteRepository.save(clienteLocalizado);
    }

    private void isCpfEmailExiste(ClienteDTO clienteDTO) {
        Optional<Pessoa> cpfPessoa = pessoaRepository.findByCpf(clienteDTO.getCpf());
        if (cpfPessoa.isPresent() && (clienteDTO.getId() == null || !cpfPessoa.get().getId().equals(clienteDTO.getId()))) {
            throw new DataIntegrityViolationException("CPF já cadastrado no sistema.");
        }

        Optional<Pessoa> emailPessoa = pessoaRepository.findByEmail(clienteDTO.getEmail());
        if (emailPessoa.isPresent() && (clienteDTO.getId() == null || !emailPessoa.get().getId().equals(clienteDTO.getId()))) {
            throw new DataIntegrityViolationException("E-mail já cadastrado no sistema.");
        }
    }

    public void deletarCliente(Integer id) {
        Cliente clienteLocalizado = buscarPorId(id);
        if (clienteLocalizado.getChamados().size() > 0) {
            throw new DataIntegrityViolationException("Técnico possui ordens de serviço e não pode ser deletado!");
        }
        clienteRepository.deleteById(id);
    }

}