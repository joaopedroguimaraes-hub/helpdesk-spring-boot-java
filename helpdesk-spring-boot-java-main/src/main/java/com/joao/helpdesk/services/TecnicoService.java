package com.joao.helpdesk.services;

import java.util.List;
import java.util.Optional;

import com.joao.helpdesk.domain.Pessoa;
import com.joao.helpdesk.domain.dtos.TecnicoDTO;
import com.joao.helpdesk.repository.PessoaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.joao.helpdesk.domain.Tecnico;
import com.joao.helpdesk.repository.TecnicoRepository;
import com.joao.helpdesk.services.exceptions.ObjectNotFoundException;

@Service
public class TecnicoService {

    @Autowired
    private TecnicoRepository tecnicoRepository;

    @Autowired
    private PessoaRepository pessoaRepository;

    public Tecnico buscarPorId(Integer id) {
        Optional<Tecnico> tecnico = tecnicoRepository.findById(id);
        return tecnico.orElseThrow(() -> new ObjectNotFoundException("Registro não encontrado! id: " + id));
    }

    public List<Tecnico> findAll() {
        return tecnicoRepository.findAll();
    }

    public Tecnico salvarTecnico(TecnicoDTO tecnicoDTO) {
        tecnicoDTO.setId(null);
        isCpfEmailExiste(tecnicoDTO);
        Tecnico novoTecnico = new Tecnico(tecnicoDTO);
        return tecnicoRepository.save(novoTecnico);
    }

    public Tecnico atualizarTecnico(Integer id, @Valid TecnicoDTO tecnicoDTO) {
        tecnicoDTO.setId(id);
        Tecnico tecnicoLocalizado = buscarPorId(id);
        isCpfEmailExiste(tecnicoDTO);
        tecnicoLocalizado = new Tecnico(tecnicoDTO);
        return tecnicoRepository.save(tecnicoLocalizado);
    }

    private void isCpfEmailExiste(TecnicoDTO tecnicoDTO) {
        Optional<Pessoa> cpfPessoa = pessoaRepository.findByCpf(tecnicoDTO.getCpf());
        if (cpfPessoa.isPresent() && (tecnicoDTO.getId() == null || !cpfPessoa.get().getId().equals(tecnicoDTO.getId()))) {
            throw new DataIntegrityViolationException("CPF já cadastrado no sistema.");
        }

        Optional<Pessoa> emailPessoa = pessoaRepository.findByEmail(tecnicoDTO.getEmail());
        if (emailPessoa.isPresent() && (tecnicoDTO.getId() == null || !emailPessoa.get().getId().equals(tecnicoDTO.getId()))) {
            throw new DataIntegrityViolationException("E-mail já cadastrado no sistema.");
        }
    }

    public void deletarTecnico(Integer id) {
        Tecnico tecnicoLocalizado = buscarPorId(id);
        if (tecnicoLocalizado.getChamados().size() > 0) {
            throw new DataIntegrityViolationException("Técnico possui ordens de serviço e não pode ser deletado!");
        }
        tecnicoRepository.deleteById(id);
    }

}