
package com.example.academia.service;

import com.example.academia.model.Unidade;
import com.example.academia.repository.UnidadeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UnidadeService {

    private final UnidadeRepository repository;

    public UnidadeService(UnidadeRepository repository) {
        this.repository = repository;
    }

    public Unidade salvar(Unidade unidade) {
        return repository.save(unidade);
    }

    public List<Unidade> listarTodos() {
        return repository.findAll();
    }

    public Optional<Unidade> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
