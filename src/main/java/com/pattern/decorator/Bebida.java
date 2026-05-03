package com.pattern.decorator;

public abstract class Bebida {
    protected String descricao = "Bebida desconhecida";

    public String getDescricao() {
        return descricao;
    }

    public abstract double getPreco();

    public String detalhesPedido() {
        return String.format("%s - R$%.2f", getDescricao(), getPreco());
    }
}
