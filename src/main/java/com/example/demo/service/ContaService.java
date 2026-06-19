package com.example.demo.service;

import com.example.demo.model.ContaBancaria;
import com.example.demo.model.Transacao;
import com.example.demo.repository.ContaRepository;
import com.example.demo.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ContaService {

    @Autowired
    private ContaRepository repository;

    @Autowired
    private TransacaoRepository transacaoRepository;

    // Regra: Criar conta validando a duplicidade de CPF
    public ContaBancaria criarConta(ContaBancaria novaConta) {
        String cpfLimpo = novaConta.getCpf().replaceAll("[^0-9]", "");
        novaConta.setCpf(cpfLimpo);

        if (repository.findByCpf(cpfLimpo).isPresent()) {
            throw new IllegalArgumentException("❌ Já existe uma conta cadastrada com este CPF.");
        }

        return repository.save(novaConta);
    }

    // 1. Método Depositar com Histórico
    public ContaBancaria depositar(int id, double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("❌ O valor do depósito deve ser maior que zero.");
        }

        ContaBancaria conta = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("❌ Conta não encontrada."));

        conta.setSaldo(conta.getSaldo() + valor);
        ContaBancaria contaAtualizada = repository.save(conta);

        // 🕒 Salva a transação no histórico
        Transacao t = new Transacao("DEPOSITO", valor, LocalDateTime.now(), conta);
        transacaoRepository.save(t);

        return contaAtualizada;
    }

    // 2. Método Sacar com Histórico
    public ContaBancaria sacar(int id, double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("❌ O valor do saque deve ser maior que zero.");
        }

        ContaBancaria conta = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("❌ Conta não encontrada."));

        if (conta.getSaldo() < valor) {
            throw new IllegalArgumentException("❌ Saldo insuficiente para realizar o saque.");
        }

        conta.setSaldo(conta.getSaldo() - valor);
        ContaBancaria contaAtualizada = repository.save(conta);

        // 🕒 Salva a transação no histórico
        Transacao t = new Transacao("SAQUE", valor, LocalDateTime.now(), conta);
        transacaoRepository.save(t);

        return contaAtualizada;
    }

    // 3. Método Transferir com Histórico
    public void transferir(int idOrigem, int idDestino, double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("❌ O valor da transferência deve ser maior que zero.");
        }

        ContaBancaria contaOrigem = repository.findById(idOrigem)
                .orElseThrow(() -> new IllegalArgumentException("❌ Conta de origem não encontrada."));

        ContaBancaria contaDestino = repository.findById(idDestino)
                .orElseThrow(() -> new IllegalArgumentException("❌ Conta de destino não encontrada."));

        if (contaOrigem.getSaldo() < valor) {
            throw new IllegalArgumentException("❌ Saldo insuficiente para realizar a transferência.");
        }

        contaOrigem.setSaldo(contaOrigem.getSaldo() - valor);
        contaDestino.setSaldo(contaDestino.getSaldo() + valor);

        repository.save(contaOrigem);
        repository.save(contaDestino);

        // 🕒 Salva o histórico para a conta de ORIGEM (Quem enviou)
        Transacao tOrigem = new Transacao("TRANSFERENCIA_ENVIADA", valor, LocalDateTime.now(), contaOrigem);
        transacaoRepository.save(tOrigem);

        // 🕒 Salva o histórico para a conta de DESTINO (Quem recebeu)
        Transacao tDestino = new Transacao("TRANSFERENCIA_RECEBIDA", valor, LocalDateTime.now(), contaDestino);
        transacaoRepository.save(tDestino);
    }

    // 4. Método novo para buscar o extrato (O que estava faltando!)
    public List<Transacao> buscarExtrato(int contaId) {
        if (!repository.existsById(contaId)) {
            throw new IllegalArgumentException("❌ Conta não encontrada.");
        }
        return transacaoRepository.findByContaIdOrderByDataHoraDesc(contaId);
    }
}