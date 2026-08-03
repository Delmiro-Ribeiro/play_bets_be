package model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Analise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @Column(nullable = false)
    private String dadosEntrada;

    
    @Column(columnDefinition = "TEXT")
    private String resultadoIa;

    
    private LocalDateTime dataCriacao = LocalDateTime.now();

    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDadosEntrada() {
        return dadosEntrada;
    }

    public void setDadosEntrada(String dadosEntrada) {
        this.dadosEntrada = dadosEntrada;
    }

    public String getResultadoIa() {
        return resultadoIa;
    }

    public void setResultadoIa(String resultadoIa) {
        this.resultadoIa = resultadoIa;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
