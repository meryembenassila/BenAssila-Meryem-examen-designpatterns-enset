package org.example;

public class TarifOption implements TarifStrategy{
    @Override
    public double calculertarif(double p, double d) {
        System.out.println("------------TarifOption-------------");
        return 10 + (0.12 *d )+ (2 * p);
    }
}
