package com.example.academia.repository;

import com.example.academia.model.Unidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnidadeRepository extends JpaRepository<Unidade, Long> {

    java.util.Optional<Unidade> findFirstByNomeIgnoreCase(String nome);
}
