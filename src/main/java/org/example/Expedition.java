package org.example;

import java.util.ArrayList;
import java.util.List;

public class Expedition {
    private Colis colis ;
    private List<Trancon> tranconList=new ArrayList<>();

    public Expedition() {
    }

    public void setColis(Colis colis) {
        this.colis = colis;
    }
}
