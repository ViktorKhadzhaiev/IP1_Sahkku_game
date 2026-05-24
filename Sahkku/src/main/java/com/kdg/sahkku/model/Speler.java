package com.kdg.sahkku.model;

import java.util.ArrayList;
import java.util.List;

public class Speler {
    private int spelerId;
    private final String spelerNaam;
    private SpelerType spelerType;
    private Moeilijkheidsgraad moeillikheidsgraad;
    private final List<Pion> pionnen;


    public Speler(String spelerNaam) {
        if (spelerNaam == null || spelerNaam.trim().isEmpty()) {
            throw new IllegalArgumentException("Speler naam mag niet leeg zijn!");
        }

        this.spelerNaam = spelerNaam;
        this.pionnen = new ArrayList<>();
    }

    public int getSpelerId() {
        return spelerId;
    }

    public void setSpelerId(int spelerId) {
        this.spelerId = spelerId;
    }

    public String getSpelerNaam() {
        return spelerNaam;
    }

    public SpelerType getSpelerType() {
        return spelerType;
    }

    public void setSpelerType(SpelerType spelerType) {
        this.spelerType = spelerType;
    }

    public void setMoeillikheidsgraad(Moeilijkheidsgraad moeillikheidsgraad) {
        this.moeillikheidsgraad = moeillikheidsgraad;
    }

    public List<Pion> getPionnen() {
        return pionnen;
    }

    public void voegPionToe(Pion pion) {
        pionnen.add(pion);
    }
}
