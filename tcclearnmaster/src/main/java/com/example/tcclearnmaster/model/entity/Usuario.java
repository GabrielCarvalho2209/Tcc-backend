package com.example.tcclearnmaster.model.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String nome;

    @Column(length = 100, unique = true, nullable = false)
    private String email;

    @Column(length = 200, nullable = false)
    private String senha;

    @Column(nullable = false)
    private LocalDateTime dataCadastro;

    @Column(length = 20, nullable = false)
    private String statusUsuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role nivelAcesso;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Folder> folders;

    public Usuario() {}

    public Usuario(Long id, String nome, String email, String senha, LocalDateTime dataCadastro, String statusUsuario, Role nivelAcesso) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.dataCadastro = dataCadastro;
        this.statusUsuario = statusUsuario;
        this.nivelAcesso = nivelAcesso;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }
    public String getStatusUsuario() { return statusUsuario; }
    public void setStatusUsuario(String statusUsuario) { this.statusUsuario = statusUsuario; }
    public Role getNivelAcesso() { return nivelAcesso; }
    public void setNivelAcesso(Role nivelAcesso) { this.nivelAcesso = nivelAcesso; }
    public List<Folder> getFolders() { return folders; }
    public void setFolders(List<Folder> folders) { this.folders = folders; }
}
