package com.kdg.sahkku.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Spel {
    private int spelId;
    private Speler gewonnenSpeler;
    private Speler startSpeler;
    private LocalTime speeltijd;
    private LocalDate datum;
    private Modus modus;
    private Grootte bordGrootte;

    public Spel(int spelId, Speler gewonnenSpeler, Speler startSpeler, LocalTime speeltijd, LocalDate datum, Modus modus, Grootte bordGrootte){}

    public int getSpelId(){
        return spelId;
    }

    public void setSpelId(int spelId){}

    public LocalDate getDatum(){
        return datum;
    }

    public void setDatum(LocalDate datum){}

    public Speler getStartSpeler(){
        return startSpeler;
    }

    public void setStartSpeler(Speler startSpeler){}

    public Speler getGewonnenSpeler(){
        return gewonnenSpeler;
    }

    public void setGewonnenSpeler(Speler gewonnenSpeler){}

    public void startSpel(){}

    public void beeindigSpel(){}

    public Speler bepaalWinnaar(){
        return gewonnenSpeler;
    }

    public void wisselVanSpeler(){}

    public void voegBeurtToe(Beurt beurt){}
}
