package com.pattern.decorator;

public class Canela extends AdicionalDecorator {
    public Canela(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " + Canela";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 0.75;
    }
}
