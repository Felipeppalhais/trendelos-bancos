
package com.example.academia.repository;

import com.example.academia.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    java.util.Optional<Cliente> findByCpf(String cpf);
}
