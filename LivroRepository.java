package com.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.biblioteca.model.Livro;
import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    List<Livro> findByTituloExato(String titulo);
    List<Livro> findByTituloContainingIgnoreCase(String titulo);
    List<Livro> findByCategoria_Id(Long categoriaId);
}