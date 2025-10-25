package com.example.Atv_JPA.repository;

import com.example.Atv_JPA.models.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LivrosRepository extends JpaRepository<Livro, Long> {
    @Query(value = "SELECT l FROM Livro l " +
            "WHERE l.quantidadeDisponivel > 0 " +
            "ORDER BY l.titulo")
    List<Livro> getLivrosDisponiveis();

    @Query(value = "SELECT l FROM Livro l " +
            "WHERE l.categoria.nome = :nome_categoria")
    List<Livro> getLivrosCategoria(@Param("nome_categoria") String nome_categoria);

    @Query(value = "SELECT l FROM Livro l " +
            "JOIN FETCH l.autores a " +
            "WHERE a.nome LIKE CONCAT('%', :nome,'%') " +
            "ORDER BY l.anoPublicacao")
    List<Livro> getLivrosPorAutor(@Param("nome") String nome);

    @Query("SELECT l.categoria.nome, COUNT(l) " +
            "FROM Livro l " +
            "GROUP BY l.categoria.nome " +
            "ORDER BY COUNT(l) DESC")
    List<Object[]> getLivrosPorCategoria();
}
