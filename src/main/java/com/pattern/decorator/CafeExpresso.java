package com.pattern.decorator;

public class CafeExpresso extends Bebida {
    public CafeExpresso() {
        this.descricao = "Café Expresso";
    }

    @Override
    public double getPreco() {
        return 5.00;
    }
}
