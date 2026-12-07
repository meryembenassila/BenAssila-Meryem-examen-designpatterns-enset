package org.example;

public class Livree implements EtatExpedition {

    @Override
    public void expedier(Expedition expedition) {
        throw new RuntimeException("Expedition deja livree");
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        throw new RuntimeException("Expedition deja livree");
    }

    @Override
    public void modifierItineraire() {
        throw new RuntimeException("Modification interdite");
    }
}