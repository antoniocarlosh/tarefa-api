package com.uninter.tarefa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uninter.tarefa.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
	
}
