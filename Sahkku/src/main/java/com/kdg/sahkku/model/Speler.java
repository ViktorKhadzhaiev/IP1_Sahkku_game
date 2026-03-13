package com.kdg.sahkku.model;

public class Speler {
    private int spelerId;
    private String spelerNaam;
    private SpelerType spelerType;
    private Gender spelerGender;
    private Moeilijkheidsgraad moeillikheidsgraad;


    public Speler(String spelerNaam) {
        if (spelerNaam == null || spelerNaam.trim().isEmpty()) {
            throw new IllegalArgumentException("Speler naam mag niet leeg zijn!");
        }

        this.spelerNaam = spelerNaam;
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

    public void setSpelerNaam(String spelerNaam) {
        if (spelerNaam == null || spelerNaam.trim().isEmpty()) {
            throw new IllegalArgumentException("Speler naam mag niet leeg zijn!");
        }

        this.spelerNaam = spelerNaam;
    }

    public SpelerType getSpelerType() {
        return spelerType;
    }

    public Gender getSpelerGender() {return spelerGender;}

    public void setSpelerGender(Gender spelerGender) {this.spelerGender = spelerGender;}

    public Moeilijkheidsgraad getMoeillikheidsgraad() {
        return moeillikheidsgraad;
    }

    public void setSpelerType(SpelerType spelerType) {
        this.spelerType = spelerType;
    }

    public void setMoeillikheidsgraad(Moeilijkheidsgraad moeillikheidsgraad) {
        this.moeillikheidsgraad = moeillikheidsgraad;
    }

    //public Beurt doeBeurt(){}

    /*public int berekenTotaleScore(){
        return
    }*/

    public void updateStatistieken(){}

    public void voegPionToe(Pion pion){}
}
