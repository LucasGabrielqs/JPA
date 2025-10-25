package com.example.Atv_JPA.repository;


import com.example.Atv_JPA.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuariosRepository extends JpaRepository<Usuario, Long> {
    @Query(value = "SELECT u FROM Usuario u WHERE u.nome LIKE CONCAT('%', :nome,'%')")
    List<Usuario> getUsuariosPorNome(@Param("nome") String nome);
}
