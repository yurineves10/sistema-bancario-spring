package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CPF;

@Entity
@Table(name = "contas")
public class ContaBancaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "❌ O nome do titular é obrigatório.")
    private String titular;

    private double saldo;

    @NotBlank(message = "❌ O CPF é obrigatório.")
    @CPF(message = "❌ O CPF informado é inválido.")
    @Column(unique = true) // Garante a trava também a nível de banco de dados
    private String cpf;

    public ContaBancaria() {
    }

    public ContaBancaria(String titular, double saldo, String cpf) {
        this.titular = titular;
        this.saldo = saldo;
        this.cpf = cpf;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
}