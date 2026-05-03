package com.pattern.decorator;

public class LeiteExtra extends AdicionalDecorator {
    public LeiteExtra(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " + Leite Extra";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 1.50;
    }
}
