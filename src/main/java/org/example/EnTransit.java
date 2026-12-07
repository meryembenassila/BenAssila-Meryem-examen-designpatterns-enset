package org.example;

public class EnTransit implements EtatExpedition {

    @Override
    public void expedier(Expedition expedition) {
        throw new RuntimeException("Expedition deja en transit");
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {

        expedition.setEtat(new Livree());

        System.out.println("Livraison confirmee : LIVREE");
    }
    @Override
    public void modifierItineraire() {
        throw new RuntimeException("Modification interdite");
    }
}