package org.example;

public class TarifStandard implements TarifStrategy{
    @Override
    public double calculertarif(double p, double d) {
        System.out.println("------------TarifStandard-------------");
        return 5 +( 0.08 * d) + (1.50 * p);
    }
}
