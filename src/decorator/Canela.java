package decorator;

import model.Bebida;

public class Canela extends BebidaDecorator{

    public Canela(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " + Canela";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 7.0;
    }
}
