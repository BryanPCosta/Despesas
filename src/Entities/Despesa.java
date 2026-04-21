package Entities;

import java.time.LocalDate;
import java.util.Date;

public class Despesa {
    private String descricao;
    private Double valor;
    private LocalDate data;
    private Categoria categoria;

    public Despesa (){

    }

    public Despesa(String descricao, Double valor, LocalDate data, Categoria categoria) {
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Despesa:" +
                "Descricao= '" + descricao + '\'' +
                ", Valor= " + valor +
                ", Data=" + data +
                ", Categoria=" + categoria ;
    }
}
