package com.uninter.tarefa.model;

import java.time.LocalDate;
import java.util.Objects;

import org.hibernate.annotations.processing.Pattern;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tarefa")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nomeTarefa;
    
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataEntrega;
    
    private String responsavel;

	public Tarefa(Long id, String nomeTarefa, LocalDate dataEntrega, String responsavel) {
		this.id = id;
		this.nomeTarefa = nomeTarefa;
		this.dataEntrega = dataEntrega;
		this.responsavel = responsavel;
	}

	public Tarefa() {
	
	}
	
	public Long getId() {
		return id;
	}

	public String getNomeTarefa() {
		return nomeTarefa;
	}

	public void setNomeTarefa(String nomeTarefa) {
		this.nomeTarefa = nomeTarefa;
	}

	public LocalDate getDataEntrega() {
		return dataEntrega;
	}

	public void setDataEntrega(LocalDate dataEntrega) {
		this.dataEntrega = dataEntrega;
	}

	public String getResponsavel() {
		return responsavel;
	}

	public void setResponsavel(String responsavel) {
		this.responsavel = responsavel;
	}

	@Override
	public int hashCode() {
		return Objects.hash(dataEntrega, id, nomeTarefa, responsavel);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tarefa other = (Tarefa) obj;
		return Objects.equals(dataEntrega, other.dataEntrega) && Objects.equals(id, other.id)
				&& Objects.equals(nomeTarefa, other.nomeTarefa) && Objects.equals(responsavel, other.responsavel);
	}

	@Override
	public String toString() {
		return "Tarefa [id=" + id + ", nomeTarefa=" + nomeTarefa + ", dataEntrega=" + dataEntrega + ", responsavel="
				+ responsavel + "]";
	}

}
