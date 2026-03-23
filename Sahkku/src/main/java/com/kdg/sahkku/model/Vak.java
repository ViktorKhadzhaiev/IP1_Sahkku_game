package com.kdg.sahkku.model;

public class Vak {
    private int vakId;
    private int rij;
    private int kolom;

    public Vak(int rij, int kolom){
        this.kolom = kolom;
        this.rij = rij;
    }

    public int getRij(){
        return rij;
    }

    public void setRij(int rij){
        this.rij = rij;
    }

    public int getKolom(){
        return kolom;
    }

    public void setKolom(int kolom){
        this.kolom = kolom;
    }

    public void beweegPion(Pion pion){

    }

    public void haalPionWeg(){}
}
