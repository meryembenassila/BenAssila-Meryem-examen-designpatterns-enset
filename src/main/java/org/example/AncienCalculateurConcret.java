package org.example;

public class AncienCalculateurConcret implements  AncienCalculateur{
    @Override
    public double prixCentimes(int poidsGrammes, double distanceKm) {
        System.out.println("----------AncienCalculateurConcret-----------------");
        return poidsGrammes*distanceKm;
    }
}
