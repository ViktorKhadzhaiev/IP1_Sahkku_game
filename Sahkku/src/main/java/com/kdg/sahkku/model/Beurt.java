package com.kdg.sahkku.model;

import java.time.LocalTime;

public class Beurt {
    private int beurtId;
    private Speler huidigeSpeler;
    private ZetKeuze zetKeuze;
    private LocalTime beurtTijd;
    private int beurtScore;

    public Beurt(int beurtId, ZetKeuze zetKeuze, Speler huidigeSpeler){}

    public void startBeurt(){}

    public void stopBeurt(){}

    /*public int berekenBeurtScore(){
        return ;
    }*/
}
