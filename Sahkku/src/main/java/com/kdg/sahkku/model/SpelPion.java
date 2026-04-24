package com.kdg.sahkku.model;

public class SpelPion {
    private final int spelerId;
    private final int pionIndex;
    private final String pionType;
    private final String looprichtingPion;
    private final String genderPion;
    private final Integer bordRij;
    private final Integer bordKolom;
    private final Integer positieOpPad;
    private final boolean isActief;
    private final boolean isUitSpel;
    private final boolean bestuurtKoning;

    public SpelPion(int spelerId,
                    int pionIndex,
                    String pionType,
                    String looprichtingPion,
                    String genderPion,
                    Integer bordRij,
                    Integer bordKolom,
                    Integer positieOpPad,
                    boolean isActief,
                    boolean isUitSpel,
                    boolean bestuurtKoning) {
        this.spelerId = spelerId;
        this.pionIndex = pionIndex;
        this.pionType = pionType;
        this.looprichtingPion = looprichtingPion;
        this.genderPion = genderPion;
        this.bordRij = bordRij;
        this.bordKolom = bordKolom;
        this.positieOpPad = positieOpPad;
        this.isActief = isActief;
        this.isUitSpel = isUitSpel;
        this.bestuurtKoning = bestuurtKoning;
    }

    public int getSpelerId() {
        return spelerId;
    }

    public int getPionIndex() {
        return pionIndex;
    }

    public String getPionType() {
        return pionType;
    }

    public String getLooprichtingPion() {
        return looprichtingPion;
    }

    public String getGenderPion() {
        return genderPion;
    }

    public Integer getBordRij() {
        return bordRij;
    }

    public Integer getBordKolom() {
        return bordKolom;
    }

    public Integer getPositieOpPad() {
        return positieOpPad;
    }

    public boolean isActief() {
        return isActief;
    }

    public boolean isUitSpel() {
        return isUitSpel;
    }

    public boolean isBestuurtKoning() {
        return bestuurtKoning;
    }
}