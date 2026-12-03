package com.exemplo.tarefas.service;

import com.exemplo.tarefas.exception.TarefaNaoEncontradaException;
import com.exemplo.tarefas.model.Tarefa;
import com.exemplo.tarefas.repository.TarefaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository repository;

    // Injecao de dependencia via construtor
    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Tarefa criar(Tarefa tarefa) {
        tarefa.setId(null);          // garante que sera uma nova tarefa
        tarefa.setConcluida(false);  // toda tarefa nasce pendente
        return repository.save(tarefa);
    }

    @Transactional(readOnly = true)
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Tarefa buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TarefaNaoEncontradaException(id));
    }

    @Transactional
    public Tarefa concluir(Long id) {
        Tarefa tarefa = buscarPorId(id);
        tarefa.setConcluida(true);
        return repository.save(tarefa);
    }

    @Transactional
    public void deletar(Long id) {
        Tarefa tarefa = buscarPorId(id);
        repository.delete(tarefa);
    }
}
