package Entities;

import java.util.Date;

public class Despesa {
    private String descricao;
    private Double valor;
    private Date data;
    private Categoria categoria;

    public Despesa (){

    }

    public Despesa(Categoria categoria, Date data, Double valor, String descricao) {
        this.categoria = categoria;
        this.data = data;
        this.valor = valor;
        this.descricao = descricao;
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

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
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
        return "Despesa{" +
                "descricao='" + descricao + '\'' +
                ", valor=" + valor +
                ", data=" + data +
                ", categoria=" + categoria +
                '}';
    }
}
