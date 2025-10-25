package com.example.Atv_JPA.repository;

import com.example.Atv_JPA.models.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    @Query(value = "SELECT DISTINCT e FROM Emprestimo e " +
            "JOIN FETCH e.livros " +
            "WHERE e.status = 'ATIVO' AND e.usuario.nome LIKE CONCAT('%', :nome,'%')")
    List<Emprestimo> EmprestimoAtivoUsuario(@Param("nome") String nome);

    @Query(value = "SELECT DISTINCT e FROM Emprestimo e " +
            "JOIN FETCH e.livros " +
            "JOIN FETCH e.usuario " +
            "WHERE e.dataDevolucaoPrevista < CURRENT_DATE AND e.status = 'ATIVO'")
    List<Emprestimo> EmprestimoAtivoData();
}
