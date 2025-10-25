package com.example.Atv_JPA.models;
import jakarta.persistence.*;


import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "emprestimo")
public class Emprestimo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    private Usuario usuario;
    private Date dataEmprestimo;
    private Date dataDevolucaoPrevista;
    private Date dataDevolucaoEfetiva;
    private double valorMulta;
    @Enumerated(EnumType.STRING)
    private StatusEnum status;
    @ManyToMany
    @JoinTable(
            name = "item_emprestimo"
            , joinColumns = @JoinColumn(name = "emprestimo_id"),
            inverseJoinColumns = @JoinColumn(name = "livro_id")
    )
    private List<Livro> livros;

    public Long getId() {
        return id;
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    public Date getDataEmprestimo() {
        return dataEmprestimo;
    }
    public void setDataEmprestimo(Date dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }
    public Date getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }
    public void setDataDevolucaoPrevista(Date dataDevolucaoPrevista) {
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }
    public Date getDataDevolucaoEfetiva() {
        return dataDevolucaoEfetiva;
    }

    public void setDataDevolucaoEfetiva(Date dataDevolucaoEfetiva) {
        this.dataDevolucaoEfetiva = dataDevolucaoEfetiva;
    }

    public double getValorMulta() {
        return valorMulta;
    }
    public void setValorMulta(double valorMulta) {
        this.valorMulta = valorMulta;
    }

    public List<Livro> getLivros() {
        return livros;
    }
    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public String imprimirInformacoesEmprestimos() {
        StringBuilder sb = new StringBuilder();

        sb.append("Empréstimo id: ").append(this.id)
                .append(" | Data do Empréstimo: ").append(this.dataEmprestimo)
                .append(" | Status: ").append(this.status).append("\n");

        sb.append("Livros: \n");
        for (Livro livro : this.livros) {
            sb.append(livro.getId()).append(" - ").append(livro.getTitulo()).append("\n");
        }

        return sb.toString();
    }

    public String imprimirInformacoesEmprestimosPorUsuario() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empréstimo id: ").append(this.id)
                .append(" | Data do Empréstimo: ").append(this.dataEmprestimo)
                .append(" | Status: ").append(this.status).append("\n")
                .append("Usuario: ").append(usuario.getNome()).append("\n");

        sb.append("Livros: \n");
        for (Livro livro : this.livros) {
            sb.append(livro.getId()).append(" - ").append(livro.getTitulo()).append("\n");
        }

        return sb.toString();
    }
}
