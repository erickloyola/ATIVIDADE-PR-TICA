package com.example.api_tarefas.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity // Anotação que indica que esta classe é uma entidade JPA
@Table(name = "tarefas") // Define o nome da tabela no banco de dados
public class Tarefa {

 @Id // Chave primária
 @GeneratedValue(strategy = GenerationType.IDENTITY) // ID auto-incremental gerenciado pelo banco
 private Long id;

 @Column(nullable = false) // Coluna não pode ser nula
 private String nome;

 private LocalDate dataEntrega;

 private String responsavel;

 // Getters e Setters (essenciais para o JPA e para a serialização JSON)

 public Long getId() {
     return id;
 }

 public void setId(Long id) {
     this.id = id;
 }

 public String getNome() {
     return nome;
 }

 public void setNome(String nome) {
     this.nome = nome;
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
}