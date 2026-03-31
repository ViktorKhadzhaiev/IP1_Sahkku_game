package com.kdg.sahkku.model;

public class Pion {
    private int pionId;
    private Speler eigenaar;
    private PionType pionType;
    private char looprichting; // l=links r=rechts d=onder u=boven
    private Gender gender;
    private boolean status;
    private boolean uitSpel;
    private boolean bestuurtKoning;
    private int positie;
    private int rij;
    private int kolom;
    private Vak vak;

    public Pion() {
    }

    public int getPionId() {
        return pionId;
    }

    public Speler getEigenaar() {
        return eigenaar;
    }

    public boolean isKoning() {
        if (pionType == PionType.KONING) {
            return true;
        } else {
            return false;
        }
    }

    public char getLooprichting() {
        return looprichting;
    }

    public Gender getGender() {
        return gender;
    }

    public boolean status() {
        return status;
    }


    public Vak getVak() {
        return vak;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setPionId(int pionId) {
        this.pionId = pionId;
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

    public void setBestuurtKoning(boolean bestuurtKoning) {
        this.bestuurtKoning = bestuurtKoning;
    }

    public boolean isUitSpel() {
        return uitSpel;
    }

    public void setUitSpel(boolean uitSpel) {
        this.uitSpel = uitSpel;
    }

    public void verplaats(int aantalVakjes) {
        if (!status) {
            return;
        }

        if (looprichting == 'R') {
            positie += aantalVakjes;
        } else {
            positie -= aantalVakjes;
        }

        if (positie < 0) {
            positie = 0;
        }
    }

    public void wijzigRichting() {
        if (looprichting == 'L') {
            looprichting = 'R';
        } else {
            looprichting = 'L';
        }
    }


    public void activeerPion() {
        this.status = true;
    }

    public void deactiveerPion() {
        this.status = false;
        this.positie = -1;
    }

    public void claimKoning() {
        this.bestuurtKoning = true;
    }

    public void verliesKoning() {
        this.bestuurtKoning = false;
    }

}
