package com.example.academia.service;

import com.example.academia.dto.InscricaoRequest;
import com.example.academia.model.Cliente;
import com.example.academia.model.Matricula;
import com.example.academia.model.Plano;
import com.example.academia.model.Unidade;
import com.example.academia.repository.ClienteRepository;
import com.example.academia.repository.MatriculaRepository;
import com.example.academia.repository.PlanoRepository;
import com.example.academia.repository.UnidadeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class InscricaoService {

    private final ClienteRepository clientes;
    private final PlanoRepository planos;
    private final UnidadeRepository unidades;
    private final MatriculaRepository matriculas;

    public InscricaoService(ClienteRepository clientes, PlanoRepository planos,
                            UnidadeRepository unidades, MatriculaRepository matriculas) {
        this.clientes = clientes;
        this.planos = planos;
        this.unidades = unidades;
        this.matriculas = matriculas;
    }

    /** Cria (ou reaproveita, pelo CPF) o cliente e registra a matrícula como "Pendente". */
    @Transactional
    public Matricula inscrever(InscricaoRequest req) {
        if (req == null || vazio(req.nome()) || vazio(req.cpf()) || vazio(req.telefone())
                || vazio(req.email()) || vazio(req.plano()) || vazio(req.unidade())) {
            throw new IllegalArgumentException("Dados da inscrição incompletos.");
        }

        Plano plano = planos.findFirstByNomeIgnoreCase(req.plano().trim())
                .orElseThrow(() -> new IllegalArgumentException("Plano não encontrado: " + req.plano()));
        Unidade unidade = unidades.findFirstByNomeIgnoreCase(req.unidade().trim())
                .orElseThrow(() -> new IllegalArgumentException("Unidade não encontrada: " + req.unidade()));

        String cpf = formatarCpf(req.cpf());
        Cliente cliente = clientes.findByCpf(cpf).orElseGet(Cliente::new);
        cliente.setNome(req.nome().trim());
        cliente.setCpf(cpf);
        cliente.setTelefone(req.telefone().trim());
        cliente.setEmail(req.email().trim());
        cliente = clientes.saveAndFlush(cliente);

        Matricula matricula = new Matricula();
        matricula.setCliente(cliente);
        matricula.setPlano(plano);
        matricula.setUnidade(unidade);
        matricula.setDataInicio(LocalDate.now());
        return matriculas.saveAndFlush(matricula);
    }

    private static boolean vazio(String s) {
        return s == null || s.isBlank();
    }

    private static String formatarCpf(String bruto) {
        String d = bruto.replaceAll("\\D", "");
        if (d.length() != 11) {
            throw new IllegalArgumentException("CPF inválido.");
        }
        return d.substring(0, 3) + "." + d.substring(3, 6) + "." + d.substring(6, 9) + "-" + d.substring(9);
    }
}
