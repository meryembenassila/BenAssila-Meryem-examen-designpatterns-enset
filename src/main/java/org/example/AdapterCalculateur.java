package org.example;

public class AdapterCalculateur implements TarifStrategy{
    AncienCalculateur ancienCalculateur;
    @Override
    public double calculertarif(double p, double d) {
        System.out.println("---------Adaptation---------------");
        double tarif_centime ;
        tarif_centime =  ancienCalculateur.prixCentimes((int) p,p*Math.pow(10,-3));
        return tarif_centime/100;
    }

    public AdapterCalculateur() {
    }

    public void setAncienCalculateur(AncienCalculateur ancienCalculateur) {
        this.ancienCalculateur = ancienCalculateur;
    }
}
