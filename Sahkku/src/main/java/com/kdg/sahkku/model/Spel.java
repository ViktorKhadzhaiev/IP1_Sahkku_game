package com.kdg.sahkku.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Spel {
    private int spelId;
    private Speler gewonnenSpeler;
    private Speler startSpeler;
    private Speler huidigeSpeler;
    private LocalTime spelTijd;
    private LocalDate datum;
    private Modus modus;
    private Grootte bordGrootte;
    private Moeilijkheidsgraad moeilijkheid;
    private boolean tipsTijdensSpelActief;
    private boolean gestart;

    private Speler speler1;
    private Speler speler2;


    public Spel() {
        this.datum = LocalDate.now();
        this.spelTijd = LocalTime.now();
        this.gestart = false;
    }

    public Spel(Speler startSpeler, LocalDate datum, Modus modus, Grootte bordGrootte, Moeilijkheidsgraad moeilijkheidsgraad) {
        this.startSpeler = startSpeler;
        this.datum = datum;
        this.modus = modus;
        this.bordGrootte = bordGrootte;
        this.moeilijkheid = moeilijkheidsgraad;
    }


    public int getSpelId() {
        return spelId;
    }

    public void setSpelId(int spelId) {
        this.spelId = spelId;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public Speler getStartSpeler() {
        return startSpeler;
    }

    public void setStartSpeler(Speler startSpeler) {
        this.startSpeler = startSpeler;
    }

    public Speler getGewonnenSpeler() {
        return gewonnenSpeler;
    }

    public void setGewonnenSpeler(Speler gewonnenSpeler) {
        this.gewonnenSpeler = gewonnenSpeler;
    }

    public void setSpeler1(Speler speler1) {
        this.speler1 = speler1;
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

    public Speler getHuidigeSpeler() {
        return huidigeSpeler;
    }

    public void setHuidigeSpeler(Speler huidigeSpeler) {
        this.huidigeSpeler = huidigeSpeler;
    }

    public LocalTime getSpelTijd() {
        return spelTijd;
    }

    public void setSpelTijd(LocalTime spelTijd) {
        this.spelTijd = spelTijd;
    }

    public boolean isGestart() {
        return gestart;
    }

    public boolean isTipsTijdensSpelActief() {
        return tipsTijdensSpelActief;
    }

    public void setTipsTijdensSpelActief(boolean tipsTijdensSpelActief) {
        this.tipsTijdensSpelActief = tipsTijdensSpelActief;
    }

    public void startSpel() {
        this.gestart = true;
        this.spelTijd = LocalTime.now();
        this.datum = LocalDate.now();
        this.huidigeSpeler = this.startSpeler;
    }

    public void beeindigSpel() {
        this.gestart = false;
    }

    public void wisselVanSpeler() {
        if (speler1 == null || speler2 == null || huidigeSpeler == null) {
            return;
        }

        if (huidigeSpeler == speler1) {
            huidigeSpeler = speler2;
        } else {
            huidigeSpeler = speler1;
        }
    }
}
