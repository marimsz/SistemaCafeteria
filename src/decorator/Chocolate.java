package decorator;

import model.Bebida;

public class Chocolate extends BebidaDecorator{

    public Chocolate(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " + Chocolate";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 3.0;
    }

}
