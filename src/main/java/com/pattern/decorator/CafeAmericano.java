package com.pattern.decorator;

public class CafeAmericano extends Bebida {
    public CafeAmericano() {
        this.descricao = "Café Americano";
    }

    @Override
    public double getPreco() {
        return 4.00;
    }
}
