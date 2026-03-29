package com.kdg.sahkku.model;

import com.kdg.sahkku.dao.DatabaseConnection;

public class SahkkuModel {
    private Speler speler1;
    private Speler speler2;
    private Grootte bordGrootte;
    private Modus modus;
    private Moeilijkheidsgraad moeilijkheidsgraad;
    private Spel huidigSpel;
    private Dobbelsteenworp dobbelsteenworp;
    private boolean databankBeschikbaar;

    public SahkkuModel() {
        DatabaseConnection connection = new DatabaseConnection();
        this.databankBeschikbaar = connection.isDatabaseBeschikbaar();
    }

    public void startNieuwSpel(Speler speler1,
                               Speler speler2,
                               Speler startSpeler,
                               Grootte bordGrootte,
                               Modus modus,
                               Moeilijkheidsgraad moeilijkheidsgraad) {

        this.speler1 = speler1;
        this.speler2 = speler2;
        this.bordGrootte = bordGrootte;
        this.modus = modus;
        this.moeilijkheidsgraad = moeilijkheidsgraad;

        this.huidigSpel = new Spel();
        this.huidigSpel.setSpeler1(speler1);
        this.huidigSpel.setSpeler2(speler2);
        this.huidigSpel.setStartSpeler(startSpeler);
        this.huidigSpel.setBordGrootte(bordGrootte);
        this.huidigSpel.setModus(modus);
        this.huidigSpel.setMoeilijkheid(moeilijkheidsgraad);
        this.huidigSpel.startSpel();
    }
    public Spel getHuidigSpel(){return this.huidigSpel;}
    public String getBordgrootteImg(){
        Grootte grootte = this.bordGrootte;

        return String.format("Spelbord_%s.png",grootte.toString());
    }
    public String getBordGrootte(){
        return this.bordGrootte.toString();
    }
    public int[] dobbel(){
        return huidigSpel.voegBeurtToe();
    }
    public void maakZet(int rij, int kolom) throws SahkkuExeption, NullPointerException{
        huidigSpel.maakZet(speler1,speler2,rij,kolom);
    }
    public String getFotoPion(int rij, int kolom){
        return huidigSpel.getFotoPion(rij,kolom);
    }

    public boolean isDatabankBeschikbaar() {
        return databankBeschikbaar;
    }

    public void setDatabankBeschikbaar(boolean databankBeschikbaar) {
        this.databankBeschikbaar = databankBeschikbaar;
    }
}
