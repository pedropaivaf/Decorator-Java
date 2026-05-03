package com.pattern.decorator;

public class Cappuccino extends Bebida {
    public Cappuccino() {
        this.descricao = "Cappuccino";
    }

    @Override
    public double getPreco() {
        return 7.50;
    }
}
