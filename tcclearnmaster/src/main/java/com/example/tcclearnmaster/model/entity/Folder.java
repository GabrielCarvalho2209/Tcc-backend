package com.example.tcclearnmaster.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Folder")
public class Folder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String nome;

    @Column(nullable = false)
    private LocalDateTime dataCadastro;

    @Column(length = 20, nullable = false)
    private String statusPasta;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    @JsonBackReference
    private Usuario usuario;

    @OneToMany(mappedBy = "folder", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Flashcard> flashcards;

    public Folder() {}

    public Folder(Long id, String nome, LocalDateTime dataCadastro, String statusPasta) {
        this.id = id;
        this.nome = nome;
        this.dataCadastro = dataCadastro;
        this.statusPasta = statusPasta;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }
    public String getStatusPasta() { return statusPasta; }
    public void setStatusPasta(String statusPasta) { this.statusPasta = statusPasta; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public List<Flashcard> getFlashcards() { return flashcards; }
    public void setFlashcards(List<Flashcard> flashcards) { this.flashcards = flashcards; }
}
