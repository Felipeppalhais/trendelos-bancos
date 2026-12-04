package com.example.academia.controller;

import com.example.academia.dto.InscricaoRequest;
import com.example.academia.model.Matricula;
import com.example.academia.service.InscricaoService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/inscricoes")
@CrossOrigin(origins = "*")
public class InscricaoController {

    private final InscricaoService service;

    public InscricaoController(InscricaoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> inscrever(@RequestBody InscricaoRequest req) {
        try {
            Matricula m = service.inscrever(req);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "idMatricula", m.getIdMatricula(),
                    "idCliente", m.getCliente().getIdCliente(),
                    "status", m.getStatus()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(Map.of("erro", e.getMessage()));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("erro", "Este e-mail ou CPF já está cadastrado em outro cliente."));
        }
    }
}
