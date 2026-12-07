package org.example;

public class Preparation implements EtatExpedition {

    @Override
    public void expedier(Expedition expedition) {

        if (!expedition.isItineraireValide()) {
            throw new RuntimeException("Itineraire invalide");
        }

        expedition.setEtat(new EnTransit());

        System.out.println("Expedition envoyee : EN TRANSIT");
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        throw new RuntimeException("L'expédition n'est pas encore en transit !");
    }

    @Override
    public void modifierItineraire() {

    }
}