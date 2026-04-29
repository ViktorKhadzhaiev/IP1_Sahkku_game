package com.kdg.sahkku.model;

import com.kdg.sahkku.model.Spel;

import java.time.LocalDate;
import java.time.LocalTime;

public class GepauzeerdSpel  {

    private int spel_id;
    private String speler1_naam;
    private String speler2_naam;
    private String startSpeler_naam;
    private String bord_grootte;
    private String modus;
    private String moeilijkheidsgraad;
    private int speler1_score;
    private int speler2_score;
    private LocalTime speeltijd;
    private LocalDate datum;

    public GepauzeerdSpel(int spel_id, String speler1_naam, String speler2_naam, String startSpeler_naam, String bordGrootte, String modus, String moeilijkheidsgraad, int score1, int score2, LocalTime speel_tijd, LocalDate datum)
    {
        this.spel_id = spel_id;
        this.speler1_naam = speler1_naam;
        this.speler2_naam = speler2_naam;
        this.startSpeler_naam = startSpeler_naam;
        this.bord_grootte = bordGrootte;
        this.modus = modus;
        this.moeilijkheidsgraad = moeilijkheidsgraad;
        this.speler1_score = score1;
        this.speler2_score = score2;
        this.speeltijd = speel_tijd;
        this.datum = datum;
    }

    public int getSpel_id() {
        return spel_id;
    }

    public String getSpeler1_naam() {
        return speler1_naam;
    }

    public String getSpeler2_naam() {
        return speler2_naam;
    }

    public String getStartSpeler_naam() {
        return startSpeler_naam;
    }

    public String getBord_grootte() {
        return bord_grootte;
    }

    public String getModus() {
        return modus;
    }

    public String getMoeilijkheidsgraad() {
        return moeilijkheidsgraad;
    }

    public int getSpeler1_score() {
        return speler1_score;
    }

    public int getSpeler2_score() {
        return speler2_score;
    }

    public LocalTime getSpeeltijd() {
        return speeltijd;
    }

    public LocalDate getDatum() {
        return datum;
    }
}

