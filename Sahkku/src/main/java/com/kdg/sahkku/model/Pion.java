package com.kdg.sahkku.model;

public class Pion {
    private int pionId;
    private Speler eigenaar;
    private PionType pionType;
    private char looprichting; // l=links r=rechts d=onder u=boven
    private Gender gender;
    private boolean isActief;
    private Vak vak;
    private boolean bestuurtKoning;

    public Pion(int pionId, Speler eigenaar, PionType pionType, char looprichting, Gender gender, int rij, int kolom, boolean isActief) {
        this.pionId = pionId;
        this.eigenaar = eigenaar;
        this.pionType = pionType;
        this.looprichting = looprichting;
        this.gender = gender;
        this.vak = new Vak(rij, kolom);
        this.isActief = isActief;
    }

    public Pion(int pionId, Speler eigenaar, PionType pionType, int rij, int kolom, boolean isActief) {
        this.pionId = pionId;
        this.eigenaar = eigenaar;
        this.pionType = pionType;
        this.vak = new Vak(rij, kolom);
        this.isActief = isActief;
    }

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

    public boolean isActief() {
        return isActief;
    }

    public void setActief(boolean actief) {
        this.isActief = actief;
    }

    public Vak getVak() {
        return vak;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void wisselLooprichting() throws SahkkuExeption {
        if (vak.getKolom() == 0) {
            if (looprichting == 'u') {
                looprichting = 'r';
            } else if (looprichting == 'l') {
                looprichting = 'd';
            } else {
                throw new SahkkuExeption("Er ging iets mis met verplaatsing in wissellooprichting");
            }
        } else if (vak.getKolom() == 1) {
            if (looprichting == 'u') {
                looprichting = 'l';
            } else if (looprichting == 'l') {
                looprichting = 'u';
            } else if (looprichting == 'r') {
                looprichting = 'd';
            } else if (looprichting == 'd') {
                looprichting = 'r';
            } else {
                throw new SahkkuExeption("Er ging iets mis met verplaatsing in wissellooprichting");
            }
        } else if (vak.getKolom() == 2) {
            if (looprichting == 'd') {
                looprichting = 'l';
            } else if (looprichting == 'r') {
                looprichting = 'u';
            } else {
                throw new SahkkuExeption("Er ging iets mis met verplaatsing in wissellooprichting");
            }
        }

    }

    public String verplaats(int worp1, int worp2, int doelRij, int doelKolom, int bordBreedte) {
        int[] mogelijkeZetten = {worp1, worp2, worp1 + worp2};
        for (int zetten : mogelijkeZetten) {
            int origineleRij = vak.getRij();
            int origineleKolom = vak.getKolom();
            char origineleRichting = looprichting;

            for (int i = 0; i < zetten; i++) {
                switch (looprichting) {
                    case 'l' -> vak.setRij(vak.getRij() - 1);
                    case 'r' -> vak.setRij(vak.getRij() + 1);
                    case 'u' -> vak.setKolom(vak.getKolom() - 1);
                    case 'd' -> vak.setKolom(vak.getKolom() + 1);
                }
                if (vak.getRij() == 0 || vak.getRij() == bordBreedte - 1) {
                    wisselLooprichting();
                }
            }
            if (vak.getRij() == doelRij && vak.getKolom() == doelKolom) {
                if (zetten == worp1 + worp2) {
                    return "beideDobbelstenen";
                }
                return "";
            }
            vak.setRij(origineleRij);
            vak.setKolom(origineleKolom);
            looprichting = origineleRichting;
        }
        return "ongeldige zet";
    }

    public void activeerPion() {
        this.isActief = true;
    }

    public void deactiveerPion() {
        this.isActief = false;
    }

    public void claimKoning() {
        this.bestuurtKoning = true;
    }
}
