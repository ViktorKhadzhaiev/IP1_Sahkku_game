package com.kdg.sahkku.model;

import java.time.LocalTime;
import java.util.List;

public class Beurt {
    private int beurtId;
    private int duurInSeconden;
    private int beurtScore;
    private Speler huidigeSpeler;
    private ZetKeuze zetKeuze;
    private LocalTime beurtTijd;
    private Dobbelsteenworp werpSteen1;
    private Dobbelsteenworp werpSteen2;
    private List<Pion> pionnen;
    private Pion geselecteerdePion;
    private LocalTime startTijd;
    private LocalTime eindTijd;
    private Spel spel;

    public Beurt(Speler huidigeSpeler, Spel spel) {
        this.huidigeSpeler = huidigeSpeler;
        this.spel = spel;
    }

//    public int[] dobbel() {
//        int[] worp = new int[2];
//        worp[0] = werpSteen1.werp();
//        worp[1] = werpSteen2.werp();
//
//        return worp;
//    }
//
//    public int[] getWorp() {
//        int[] worp = new int[2];
//        worp[0] = werpSteen1.getWorp();
//        worp[1] = werpSteen2.getWorp();
//
//        return worp;
//    }
//
//    public String getFotoPion(Pion pion){
//        String foto = "";
//        if (pion.getVak() != null) {
//            if(pion.status()){
//                if(pion.getGender() == Gender.VROUWEN){
//                    foto = "vrouw";
//                } else if (pion.getGender() == Gender.MANNEN) {
//                    foto = "man";
//                } else {
//                    foto = "wit";
//                }
//            }
//            else {
//                foto = "wit";
//            }
//
//            if(!pion.isKoning()){
//                if(pion.getLooprichting() == 'r'){
//
//                }
//            }else {
//                foto += "-koning";
//            }
//        }
//        else {
//            return "doorzichtig";
//        }
//        return foto;
//    }
//    public String getFotoPion(int rij, int kolom){
//        Pion pion = null;
//        String foto = "";
//        for (int i = 0; i < pionnen.size(); i++) {
//            Pion pionIt = pionnen.get(i);
//            if (pionIt.getVak().getRij() == rij && pionIt.getVak().getKolom() == kolom) {
//                pion = pionIt;
//            }
//        }
//        if (pion != null) {
//            if(pion.status()){
//                if(pion.getGender() == Gender.VROUWEN){
//                    foto = "vrouw";
//                } else if (pion.getGender() == Gender.MANNEN) {
//                    foto = "man";
//                } else {
//                    foto = "wit";
//                }
//            }
//            else {
//                foto = "wit";
//            }
//
//            if(!pion.isKoning()){
//                if(pion.getLooprichting() == 'r'){
//                    foto += "-rechts";
//                }
//                else {
//                    foto += "-links";
//                }
//            }else {
//                foto += "-koning";
//            }
//        }
//        else {
//            return "doorzichtig";
//        }
//        return foto;
//    }

    public Speler getHuidigeSpeler() {
        return huidigeSpeler;
    }

    public int getBeurtId() {
        return beurtId;
    }

    public void setBeurtId(int beurtId) {
        this.beurtId = beurtId;
    }

    public void setHuidigeSpeler(Speler huidigeSpeler) {
        this.huidigeSpeler = huidigeSpeler;
    }

    public ZetKeuze getZetKeuze() {
        return zetKeuze;
    }

    public void setZetKeuze(ZetKeuze zetKeuze) {
        this.zetKeuze = zetKeuze;
    }

    public Spel getSpel() {
        return spel;
    }

    public void setSpel(Spel spel) {
        this.spel = spel;
    }

    public int getBeurtScore() {
        return beurtScore;
    }

    public int getDuurInSeconden() {
        return duurInSeconden;
    }

    public void setBeurtScore(int beurtScore) {
        this.beurtScore = beurtScore;
    }

    public void startBeurt() {
        this.startTijd = LocalTime.now();
    }

    public void stopBeurt() {
        this.eindTijd = LocalTime.now();

        if (startTijd != null && eindTijd != null) {
            this.duurInSeconden = (int) java.time.Duration.between(startTijd, eindTijd).getSeconds();
        }
    }

    /*public int berekenBeurtScore(){
        return ;
    }*/
}
