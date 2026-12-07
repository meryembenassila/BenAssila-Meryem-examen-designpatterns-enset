package org.example;

public class OptionSuivi extends Decorator {
    public OptionSuivi(TarifStrategy tarifStrategy) {
        super(tarifStrategy);
    }

    @Override
    public double calculertarif(double p, double d) {
        System.out.println("----------Decorateur par OptionSuivi---------------");
        return tarifStrategy.calculertarif(p,d)+7;
    }
}
