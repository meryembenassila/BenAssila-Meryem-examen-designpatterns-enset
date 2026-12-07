package org.example;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class Expedition {
    private Colis colis ;
    private List<Trancon> tranconList=new ArrayList<>();

    private TarifStrategy tarifStrategy;

    public Expedition() {
    }

    public void setColis(Colis colis) {
        this.colis = colis;
    }

    public void addTrancon(Trancon trancon){


        if (tranconList.size()==0){
            tranconList.add(trancon);
        }else {
            Trancon lasttrancon = tranconList.get(tranconList.size() - 1);
           if((lasttrancon.getSite_arrivee()).equals(trancon.getSite_depart())){
               tranconList.add(trancon);
           }else{
               throw new RuntimeException("trancon invalide  car l'arrivé du dernier trancon est differnt de depart du trancon actuelle ");
           }
        }
    }

    public double estimerCout() {
        double cout = 0;

        for (Trancon trancon : tranconList) {
            cout += trancon.tarifStrategy.calculertarif(
                    colis.getPoids(),
                    trancon.getDistance()
            );
        }

        return cout;
    }

    private EtatExpedition etat = new Preparation();

    public void setEtat(EtatExpedition etat) {
        this.etat = etat;
    }

    public boolean isItineraireValide() {
        return colis != null && !tranconList.isEmpty();
    }



    @SecuredByAspect(roles={"AGENT"})
    public void expedier() {
        etat.expedier(this);
    }


    @SecuredByAspect(roles={"AGENT"})
    public void confirmerLivraison() {
        etat.confirmerLivraison(this);
    }

    public String getEtat() {
        return etat.getClass().getSimpleName();
    }


}
