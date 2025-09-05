package com.uninter.tarefa.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uninter.tarefa.model.Tarefa;
import com.uninter.tarefa.repository.TarefaRepository;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {
	
	@Autowired
	private TarefaRepository tarefaRepository;
	
	//Listar tarefas
	@GetMapping("/listarTarefas")
	public List<Tarefa> listar(){
		return tarefaRepository.findAll();
	}
	
	//Criar nova tarefa
	@PostMapping("/salvar")
	public Tarefa salvar(@RequestBody Tarefa tarefa) {
		return tarefaRepository.save(tarefa);
	}
	
	//Editar tarefa
	@PutMapping("/atualizar/{id}")
	public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa) {
		return tarefaRepository.findById(id)
				.map(t -> {
					t.setNomeTarefa(tarefa.getNomeTarefa());
					t.setDataEntrega(tarefa.getDataEntrega());
					t.setResponsavel(tarefa.getResponsavel());
					return ResponseEntity.ok(tarefaRepository.save(t));	
				
				})
				.orElse(ResponseEntity.notFound().build());
	}
	
	//Deletar tarefa
	@DeleteMapping("/deletar/{id}")
	public ResponseEntity<Object> deletar(@PathVariable Long id){
		return tarefaRepository.findById(id)
				.map(t -> {
					tarefaRepository.delete(t);
					return ResponseEntity.noContent().build();
				}) 
				.orElse(ResponseEntity.notFound().build());
	}
}
