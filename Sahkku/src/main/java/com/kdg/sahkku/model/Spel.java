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
    private Moeilijkheidsgraad moeilijkheid;

    private Speler speler1;
    private Speler speler2;

    public Spel(int spelId, Speler gewonnenSpeler, Speler startSpeler, LocalTime speeltijd, LocalDate datum, Modus modus, Grootte bordGrootte){}

    public Spel() {
    }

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

    public Speler getSpeler1() {
        return speler1;
    }

    public void setSpeler1(Speler speler1) {
        this.speler1 = speler1;
    }

    public Speler getSpeler2() {
        return speler2;
    }

    public void setSpeler2(Speler speler2) {
        this.speler2 = speler2;
    }

    public Modus getModus() {
        return modus;
    }

    public void setModus(Modus modus) {
        this.modus = modus;
    }

    public Grootte getBordGrootte() {
        return bordGrootte;
    }

    public void setBordGrootte(Grootte bordGrootte) {
        this.bordGrootte = bordGrootte;
    }

    public Moeilijkheidsgraad getMoeilijkheid() {
        return moeilijkheid;
    }

    public void setMoeilijkheid(Moeilijkheidsgraad moeilijkheid) {
        this.moeilijkheid = moeilijkheid;
    }

    public void startSpel() {
        this.speeltijd = LocalTime.now();
        this.datum = LocalDate.now();
    }

    public void beeindigSpel(){}

    public Speler bepaalWinnaar(){
        return gewonnenSpeler;
    }

    public void wisselVanSpeler(){}

    public void voegBeurtToe(Beurt beurt){}
}
