package com.kdg.sahkku.model;

import java.time.LocalTime;

public class Beurt {
    private int duurInSeconden;
    private final Speler huidigeSpeler;
    private LocalTime startTijd;
    private LocalTime eindTijd;
    private Spel spel;

    public Beurt(Speler huidigeSpeler, Spel spel) {
        this.huidigeSpeler = huidigeSpeler;
        this.spel = spel;
    }

    public Speler getHuidigeSpeler() {
        return huidigeSpeler;
    }

    public Spel getSpel() {
        return spel;
    }

    public void setSpel(Spel spel) {
        this.spel = spel;
    }

    public int getDuurInSeconden() {
        return duurInSeconden;
    }

    public void startBeurt() {
        this.startTijd = LocalTime.now();
    }

    public void stopBeurt() {
        this.eindTijd = LocalTime.now();

        if (startTijd != null && eindTijd != null) {
            this.duurInSeconden = (int) java.time.Duration.between(startTijd, eindTijd).getSeconds();
        }
    }
}
