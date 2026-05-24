package com.kdg.sahkku.model;

public class Pion {
    private Speler eigenaar;
    private PionType pionType;
    private char looprichting;
    private boolean status;
    private boolean uitSpel;
    private boolean bestuurtKoning;
    private int positie;
    private int rij;
    private int kolom;
    private boolean verslagen;

    public Pion() {
        verslagen = false;
    }

    public Speler getEigenaar() {
        return eigenaar;
    }

    public char getLooprichting() {
        return looprichting;
    }

    public void setEigenaar(Speler eigenaar) {
        this.eigenaar = eigenaar;
    }

    public PionType getPionType() {
        return pionType;
    }

    public void setPionType(PionType pionType) {
        this.pionType = pionType;
    }

    public void setLooprichting(char looprichting) {
        this.looprichting = looprichting;
    }

    public void wisselLooprichting() {
        if (this.looprichting == 'L') {
            this.looprichting = 'R';
        } else {
            this.looprichting = 'L';
        }
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public int getPositie() {
        return positie;
    }

    public void setPositie(int positie) {
        this.positie = positie;
    }

    public int getRij() {
        return rij;
    }

    public void setRij(int rij) {
        this.rij = rij;
    }

    public int getKolom() {
        return kolom;
    }

    public void setKolom(int kolom) {
        this.kolom = kolom;
    }

    public boolean isBestuurtKoning() {
        return bestuurtKoning;
    }

    public boolean isUitSpel() {
        return uitSpel;
    }

    public void setUitSpel(boolean uitSpel) {
        this.uitSpel = uitSpel;
    }

    public void activeerPion() {
        this.status = true;
    }

    public void deactiveerPion() {
        this.status = false;
        this.positie = -1;
    }

    public void verslaagPion() {
        this.verslagen = true;
    }

    public boolean getVerslagen() {
        return verslagen;
    }

    public void claimKoning() {
        this.bestuurtKoning = true;
    }

    public void verliesKoning() {
        this.bestuurtKoning = false;
    }

}
