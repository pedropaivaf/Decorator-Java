package com.pattern.decorator;

public abstract class AdicionalDecorator extends Bebida {
    protected final Bebida bebida;

    public AdicionalDecorator(Bebida bebida) {
        if (bebida == null) throw new IllegalArgumentException("Bebida não pode ser nula");
        this.bebida = bebida;
    }

    @Override
    public abstract String getDescricao();
}
