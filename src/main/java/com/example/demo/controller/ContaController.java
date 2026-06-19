package com.example.demo.controller;

import com.example.demo.model.ContaBancaria;
import com.example.demo.repository.ContaRepository;
import com.example.demo.service.ContaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/contas")
public class ContaController {

    @Autowired
    private ContaRepository repository;

    @Autowired
    private ContaService service;

    @GetMapping
    public List<ContaBancaria> listarTodas() {
        return repository.findAll();
    }

    // Atualize apenas o método criarConta adicionando o @Valid
    @PostMapping
    public ResponseEntity<Object> criarConta(@RequestBody ContaBancaria novaConta) {
        try {
            ContaBancaria contaSalva = service.criarConta(novaConta);
            return ResponseEntity.ok("🟢 Conta criada com sucesso! ID: " + contaSalva.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}/depositar")
    public ResponseEntity<Object> depositar(@PathVariable int id, @RequestBody Map<String, Double> body) {
        try {
            double valor = body.get("valor");
            ContaBancaria contaAtualizada = service.depositar(id, valor);
            return ResponseEntity.ok(contaAtualizada);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}/sacar")
    public ResponseEntity<Object> sacar(@PathVariable int id, @RequestBody Map<String, Double> body) {
        try {
            double valor = body.get("valor");
            ContaBancaria contaAtualizada = service.sacar(id, valor);
            return ResponseEntity.ok(contaAtualizada);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/transferir")
    public ResponseEntity<String> transferir(@RequestBody Map<String, Object> body) {
        try {
            int origem = (int) body.get("origemId");
            int destino = (int) body.get("destinoId");
            double valor = Double.parseDouble(body.get("valor").toString());

            service.transferir(origem, destino, valor);
            return ResponseEntity.ok("💸 Transferência de R$ " + valor + " realizada com sucesso!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    // GET: http://localhost:8080/contas/1/extrato
    @GetMapping("/{id}/extrato")
    public ResponseEntity<Object> obterExtrato(@PathVariable int id) {
        try {
            List<com.example.demo.model.Transacao> extrato = service.buscarExtrato(id);
            return ResponseEntity.ok(extrato);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}