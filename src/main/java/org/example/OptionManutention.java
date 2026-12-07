package org.example;

public class OptionManutention extends Decorator{
    public OptionManutention(TarifStrategy tarifStrategy) {
        super(tarifStrategy);
    }

    @Override
    public double calculertarif(double p, double d) {
        System.out.println("----------Decorateur par OptionManutention---------------");
        return tarifStrategy.calculertarif(p,d)+3;
    }
}
