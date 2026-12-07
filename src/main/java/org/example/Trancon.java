package org.example;

public class Trancon {
    private Site site_depart;
    private Site site_arrivee;
    private double distance;
    public TarifStrategy tarifStrategy = new TarifStandard();


    public Trancon(Site site_depart, Site site_arrivee, double distance) {
        this.site_depart = site_depart;
        this.site_arrivee = site_arrivee;
        if(distance>0){
            this.distance = distance;
        }else{
            throw new RuntimeException("distance doit etre positif ");
        }

    }


    public Site getSite_depart() {
        return site_depart;
    }

    public Site getSite_arrivee() {
        return site_arrivee;
    }

    public double getDistance() {
        return distance;
    }

    public void setTarifStrategy(TarifStrategy tarifStrategy) {
        this.tarifStrategy = tarifStrategy;
    }
}
