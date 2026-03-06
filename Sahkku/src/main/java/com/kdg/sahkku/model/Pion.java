package com.kdg.sahkku.model;

public class Pion {
    private int pionId;
    private Speler eigenaar;
    private PionType pionType;
    private char looprichting;
    private Gender gender;
    private boolean status;

    public Pion(int pionId, Speler eigenaar, PionType pionType, char looprichting, Gender gender, Vak rij, Vak kolom){}
}
