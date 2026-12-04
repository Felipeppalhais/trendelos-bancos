package com.example.academia.repository;

import com.example.academia.model.Plano;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanoRepository extends JpaRepository<Plano, Long> {

    java.util.Optional<Plano> findFirstByNomeIgnoreCase(String nome);
}
