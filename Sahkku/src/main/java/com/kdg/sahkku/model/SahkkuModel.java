package com.kdg.sahkku.model;

public class SahkkuModel {
    private Speler speler1;
    private Speler speler2;
    private Grootte bordGrootte;
    private Modus modus;
    private Moeilijkheidsgraad moeilijkheidsgraad;
    private Spel huidigSpel;
    private Dobbelsteenworp dobbelsteenworp;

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
}
