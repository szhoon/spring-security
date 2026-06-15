package com.gabi.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gabi.br.entities.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
}
