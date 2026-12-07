package org.example;

public class Colis {
    private String reference;
    private double poids ;

    public Colis(String reference, double poids) {

        this.reference = reference;
        if(poids>0){
            this.poids = poids;
        }else{
            throw new RuntimeException("poids doit etre positif ");
        }

    }

    public double getPoids() {
        return poids;
    }
}
