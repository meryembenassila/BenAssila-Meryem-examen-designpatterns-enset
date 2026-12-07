package org.example;

public abstract class Decorator implements TarifStrategy{
    TarifStrategy tarifStrategy;

    public Decorator(TarifStrategy tarifStrategy) {
        this.tarifStrategy = tarifStrategy;
    }
}
