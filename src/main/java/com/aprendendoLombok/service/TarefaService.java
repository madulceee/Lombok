package com.aprendendoLombok.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.aprendendoLombok.entity.Tarefa;
import com.aprendendoLombok.repository.TarefaRepository;

@Service
public class TarefaService {

	final private TarefaRepository tarefaRepository;

	public TarefaService(TarefaRepository tarefaRepository) {
			this.tarefaRepository = tarefaRepository;
		}

	public List<Tarefa> buscarTodosTarefas() {
		return tarefaRepository.findAll();
	}

	public Tarefa buscarTarefasPorId(Long id) {
		Optional<Tarefa> hospede = tarefaRepository.findById(id);
		return hospede.orElse(null);
	}

	public Tarefa salvarTarefas(Tarefa atTarefa) {
		return tarefaRepository.save(atTarefa);
	}

	public Tarefa alterarTarefa(Long id, Tarefa alterarU) {
	Optional<Tarefa> existeTarefa = tarefaRepository.findById(id);
	if (existeTarefa.isPresent()) {
	Tarefa tarefa = existeTarefa.get();
	BeanUtils.copyProperties(alterarU, tarefa, "id");
	return tarefaRepository.save(tarefa);
		}
	return alterarU;
	}

	public Boolean apagarTarefa(Long id) {
		Optional<Tarefa> exeTarefa = tarefaRepository.findById(id);
		if (exeTarefa.isPresent()) {
			tarefaRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
