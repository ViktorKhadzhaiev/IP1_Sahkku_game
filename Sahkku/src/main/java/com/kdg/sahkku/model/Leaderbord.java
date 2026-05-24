package com.kdg.sahkku.model;

import java.time.LocalTime;

public class Leaderbord {
    private final String speler;
    private final Integer spellenGespeeld;
    private final Integer totaalScore;
    private final Integer gewonnen;
    private final LocalTime totaalGespeeld;
    private final LocalTime gemTijdZet;
    private final double gemZetten;

    public Leaderbord(String speler, Integer spellenGespeeld, Integer totaalScore, Integer gewonnen, LocalTime totaalGespeeld, double gemZetten, LocalTime gemTijdZet) {
        this.speler = speler;
        this.spellenGespeeld = spellenGespeeld;
        this.totaalScore = totaalScore;
        this.gewonnen = gewonnen;
        this.totaalGespeeld = totaalGespeeld;
        this.gemZetten = gemZetten;
        this.gemTijdZet = gemTijdZet;
    }

    public String getSpeler() {
        return speler;
    }

    public Integer getSpellenGespeeld() {
        return spellenGespeeld;
    }

    public Integer getTotaalScore() {
        return totaalScore;
    }

    public Integer getGewonnen() {
        return gewonnen;
    }

    public LocalTime getTotaalGespeeld() {
        return totaalGespeeld;
    }

    public double getWinPercentage() {
        if (spellenGespeeld == 0) {
            return 0;
        }

        return Math.round(((double) gewonnen / spellenGespeeld * 100) * 10.0) / 10.0;
    }

    public double getgemZetten() {
        return Math.round(gemZetten * 10.0) / 10.0;
    }

    public LocalTime getGemTijdZet() {
        return gemTijdZet;
    }

    public Integer getVerloren() {
        return Math.max(0, spellenGespeeld - gewonnen);
    }

    public String toString() {
        return String.format("%-30s %-25d %-21d %-15d %-17.0f %-30s %-22.1s %-20s %d",
                getSpeler(), getSpellenGespeeld(), getGewonnen(), getVerloren(), getWinPercentage(), getTotaalGespeeld(),
                getgemZetten(), getGemTijdZet(), getTotaalScore());
    }
}
