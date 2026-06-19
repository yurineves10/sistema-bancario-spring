package com.example.demo.repository;

import com.example.demo.model.ContaBancaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContaRepository extends JpaRepository<ContaBancaria, Integer> {
    // O Spring Data gera a query SQL automaticamente apenas pelo nome do método!
    Optional<ContaBancaria> findByCpf(String cpf);
}