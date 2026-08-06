package com.example.biblioteca.model;

import jakarta.persistence.*;

@Entity
@Table(name = "livro")

public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String genero;
    private int numeroPags;

    @ManyToOne
    private Editora editora;

    @ManyToOne
    private Autor autor;

    public Livro(String nome, String genero, int numeroPags, Editora editora, Autor autor) {
        this.nome = nome;
        this.genero = genero;
        this.numeroPags = numeroPags;
        this.editora = editora;
        this.autor = autor;
    }

    public Livro() {}

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getGenero() {
        return genero;
    }

    public int getNumeroPags() {
        return numeroPags;
    }

    public Editora getEditora() {
        return editora;
    }

    public Autor getAutor() {
        return autor;
    }
}
