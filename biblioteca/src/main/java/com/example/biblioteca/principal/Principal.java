package com.example.biblioteca.principal;

import com.example.biblioteca.model.Autor;
import com.example.biblioteca.model.Editora;
import com.example.biblioteca.model.Livro;
import com.example.biblioteca.repository.AutorRepository;
import com.example.biblioteca.repository.EditoraRepository;
import com.example.biblioteca.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Principal implements CommandLineRunner {
    private final AutorRepository autorRepository;
    private final LivroRepository livroRepository;
    private final EditoraRepository editoraRepository;


    @Autowired
    public Principal(AutorRepository autorRepository, LivroRepository livroRepository, EditoraRepository editoraRepository) {
        this.autorRepository = autorRepository;
        this.livroRepository = livroRepository;
        this.editoraRepository = editoraRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Editora editora = new Editora("Salamel");
        Autor autor = new Autor("João Pedro Salama Rangel", 24);
        Livro livro = new Livro("Os cavalos da PUTARIA", "Aventura/PORNO", 378, editora, autor);
        editora.getLivros().add(livro);
        autor.getLivros().add(livro);
        autorRepository.save(autor);
        editoraRepository.save(editora);
        livroRepository.save(livro);

    }
}


