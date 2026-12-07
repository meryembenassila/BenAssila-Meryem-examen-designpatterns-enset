package org.example;

import org.springframework.stereotype.Component;

@Component
public class TarifStandard implements TarifStrategy{

    @Override
    @Log
    public double calculertarif(double p, double d) {
        System.out.println("------------TarifStandard-------------");
        return 5 +( 0.08 * d) + (1.50 * p);
    }
}
