package com.example.Atv_JPA;

import com.example.Atv_JPA.repository.EmprestimoRepository;
import com.example.Atv_JPA.repository.LivrosRepository;
import com.example.Atv_JPA.repository.UsuariosRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.Atv_JPA.models.*;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class AtvJpaApplication {

	public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(AtvJpaApplication.class, args);
        LivrosRepository livrosRepository = context.getBean(LivrosRepository.class);
        UsuariosRepository usuariosRepository = context.getBean(UsuariosRepository.class);
        EmprestimoRepository emprestimoRepository = context.getBean(EmprestimoRepository.class);

        // Questão 1
        List<Livro> livrosDisponiveis = livrosRepository.getLivrosDisponiveis();
        livrosDisponiveis.forEach(l -> System.out.println(l.getTitulo()));

        // Questão 2
        List<Livro> livrosCategoria = livrosRepository.getLivrosCategoria("Romance");
        livrosCategoria.forEach(l -> System.out.println(l.getTitulo()));

        // Questão 3
        List<Usuario> usuariosPorNome = usuariosRepository.getUsuariosPorNome("Silva");
        usuariosPorNome.forEach(u -> System.out.println(u.getNome()));

        // Questão 4
        List<Emprestimo> emprestimosAtivosPorUsuario = emprestimoRepository.EmprestimoAtivoUsuario("Silva");
        for (Emprestimo emprestimo : emprestimosAtivosPorUsuario) {
            System.out.println(emprestimo.imprimirInformacoesEmprestimos());
        }

        // Questão 5
        List<Livro> livroPorAutor = livrosRepository.getLivrosPorAutor("Austen");
        livroPorAutor.forEach(l -> System.out.println("Titulo: " + l.getTitulo() + " Ano de Publicacao: " + l.getAnoPublicacao()));

        // Questão 6
        List<Emprestimo> emprestimosAtrasados = emprestimoRepository.EmprestimoAtivoData();
        for (Emprestimo emprestimo : emprestimosAtrasados) {
            System.out.println(emprestimo.imprimirInformacoesEmprestimosPorUsuario());
        };

        // Questão 7
        List<Object[]> livroQuantCategoria = livrosRepository.getLivrosPorCategoria();
        for (Object[] row : livroQuantCategoria) {
            String categoria = (String) row[0];
            Long quantidade = (Long) row[1];
            System.out.println(categoria + " = " + quantidade + " livros");
        }


	}

}
