
package com.example.academia.service;

import com.example.academia.model.Plano;
import com.example.academia.repository.PlanoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlanoService {

    private final PlanoRepository repository;

    public PlanoService(PlanoRepository repository) {
        this.repository = repository;
    }

    public Plano salvar(Plano plano) {
        return repository.save(plano);
    }

    public List<Plano> listarTodos() {
        return repository.findAll();
    }

    public Optional<Plano> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
