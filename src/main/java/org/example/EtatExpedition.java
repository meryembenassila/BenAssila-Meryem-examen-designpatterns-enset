package org.example;


public interface EtatExpedition {
    void expedier(Expedition expedition);
    void confirmerLivraison(Expedition expedition);
    void modifierItineraire();
}