package com.aprendendoLombok.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aprendendoLombok.entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

}