package com.kdg.sahkku.model;

import java.time.LocalTime;
import java.util.List;

public class Beurt {
    private int beurtId;
    private int duurInSeconden;
    private int beurtScore;
    private Speler huidigeSpeler;
    private ZetKeuze zetKeuze;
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

    public int getBeurtId() {
        return beurtId;
    }

    public void setBeurtId(int beurtId) {
        this.beurtId = beurtId;
    }

    public void setHuidigeSpeler(Speler huidigeSpeler) {
        this.huidigeSpeler = huidigeSpeler;
    }

    public ZetKeuze getZetKeuze() {
        return zetKeuze;
    }

    public void setZetKeuze(ZetKeuze zetKeuze) {
        this.zetKeuze = zetKeuze;
    }

    public Spel getSpel() {
        return spel;
    }

    public void setSpel(Spel spel) {
        this.spel = spel;
    }

    public int getBeurtScore() {
        return beurtScore;
    }

    public int getDuurInSeconden() {
        return duurInSeconden;
    }

    public void setBeurtScore(int beurtScore) {
        this.beurtScore = beurtScore;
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

    /*public int berekenBeurtScore(){
        return ;
    }*/
}
