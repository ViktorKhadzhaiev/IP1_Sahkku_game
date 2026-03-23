package com.kdg.sahkku.model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Beurt {
    private int beurtId;
    private Speler huidigeSpeler;
    private ZetKeuze zetKeuze;
    private LocalTime beurtTijd;
    private int beurtScore;
    private Dobbelsteenworp werpSteen1;
    private Dobbelsteenworp werpSteen2;
    private List<Pion> pionnen;
    private Pion geselecteerdePion;

    public Beurt(int beurtId, ZetKeuze zetKeuze, Speler huidigeSpeler) {

    }

    public Beurt(int beurtId, Speler huidigeSpeler, int aantalPionnen) {
        this.beurtId = beurtId;
        this.huidigeSpeler = huidigeSpeler;
        this.werpSteen1 = new Dobbelsteenworp();
        this.werpSteen2 = new Dobbelsteenworp();
        this.pionnen = new ArrayList<>();
        int teller = 0;
        for (int i = 0; i < aantalPionnen-1; i++) {
            pionnen.add(new Pion(teller++, huidigeSpeler, PionType.SOLDAAT, 'l', Gender.VROUWEN, i+1, 0, false));
            pionnen.add(new Pion(teller++, huidigeSpeler, PionType.SOLDAAT, 'r', Gender.MANNEN, i, 2, false));
        }
        pionnen.add(new Pion(teller++, huidigeSpeler, PionType.KONING, aantalPionnen/2, 1, false));
        pionnen.add(new Pion(teller++, huidigeSpeler, PionType.SOLDAAT, 'd', Gender.VROUWEN, 0, 0, false));
        pionnen.add(new Pion(teller++, huidigeSpeler, PionType.SOLDAAT, 'u', Gender.MANNEN, aantalPionnen-1, 2, false));

    }

    public void startBeurt() {
        beurtTijd = LocalTime.now();
    }

    public void stopBeurt() {

    }

    /*public int berekenBeurtScore(){
        return ;
    }*/
    public Speler getHuidigeSpeler() {
        return huidigeSpeler;
    }

    public int[] dobbel() {
        int[] worp = new int[2];
        worp[0] = werpSteen1.werp();
        worp[1] = werpSteen2.werp();

        return worp;
    }

    public int[] getWorp() {
        int[] worp = new int[2];
        worp[0] = werpSteen1.getWorp();
        worp[1] = werpSteen2.getWorp();

        return worp;
    }

    public void maakZet(Speler speler1, Speler speler2, int rij, int kolom,int bordBreedte) throws SahkkuExeption,NullPointerException{
        String foto = "";
        //is de pion zichtbaar? (vak met pion)
        Pion pion = null;
        for (int i = 0; i < pionnen.size(); i++) {
            Pion pionIt = pionnen.get(i);
            if (pionIt.getVak().getRij() == rij && pionIt.getVak().getKolom() == kolom) {
                pion = pionIt;
            }
        }
        if (pion != null) {
            //eigen pion
            if ((pion.getGender() == Gender.VROUWEN && huidigeSpeler == speler2) || (pion.getGender() == Gender.MANNEN && huidigeSpeler == speler1)) {
                if(geselecteerdePion == null){
                    geselecteerdePion = pion;

                    //niet actief
                    if (!pion.isActief()) {
                        pion.setActief(true);
                        zetKeuze = ZetKeuze.ACTIVEREN;
                    }
                }
                else {
                    throw new SahkkuExeption("daar sta je al!");
                }

            } else {
                //andere speler pion
                if ((pion.getGender() == Gender.VROUWEN && huidigeSpeler == speler1) || (pion.getGender() == Gender.MANNEN && huidigeSpeler == speler2)) {
                    if (geselecteerdePion != null) {
                        String messageVerplaatsing = geselecteerdePion.verplaats(werpSteen1.getWorp(), werpSteen2.getWorp(),rij,kolom,bordBreedte);
                        if (messageVerplaatsing.isEmpty() || messageVerplaatsing.equals("beideDobbelstenen")) {

                        }
                        else {
                            throw new SahkkuExeption(messageVerplaatsing);
                        }
                    }else {
                        throw new SahkkuExeption("selecteer eerst een van uw pionnen");
                    }
                }
            }
        }else {
            if (geselecteerdePion != null) {
                String messageVerplaatsing = geselecteerdePion.verplaats(werpSteen1.getWorp(), werpSteen2.getWorp(),rij,kolom,bordBreedte);
                if (messageVerplaatsing.isEmpty() || messageVerplaatsing.equals("beideDobbelstenen")) {
                    if(messageVerplaatsing.equals("beideDobbelstenen")){
                        stopBeurt();
                    }
                    else {
                        geselecteerdePion = null;
                    }
                }
                else {
                    throw new SahkkuExeption(messageVerplaatsing);
                }
            }else {
                throw new SahkkuExeption("selecteer eerst een van uw pionnen");
            }
        }
    }
    public String getFotoPion(Pion pion){
        String foto = "";
        if (pion.getVak() != null) {
            if(pion.isActief()){
                if(pion.getGender() == Gender.VROUWEN){
                    foto = "vrouw";
                } else if (pion.getGender() == Gender.MANNEN) {
                    foto = "man";
                } else {
                    foto = "wit";
                }
            }
            else {
                foto = "wit";
            }

            if(!pion.isKoning()){
                if(pion.getLooprichting() == 'r'){

                }
            }else {
                foto += "-koning";
            }
        }
        else {
            return "doorzichtig";
        }
        return foto;
    }
    public String getFotoPion(int rij, int kolom){
        Pion pion = null;
        String foto = "";
        for (int i = 0; i < pionnen.size(); i++) {
            Pion pionIt = pionnen.get(i);
            if (pionIt.getVak().getRij() == rij && pionIt.getVak().getKolom() == kolom) {
                pion = pionIt;
            }
        }
        if (pion != null) {
            if(pion.isActief()){
                if(pion.getGender() == Gender.VROUWEN){
                    foto = "vrouw";
                } else if (pion.getGender() == Gender.MANNEN) {
                    foto = "man";
                } else {
                    foto = "wit";
                }
            }
            else {
                foto = "wit";
            }

            if(!pion.isKoning()){
                if(pion.getLooprichting() == 'r'){
                    foto += "-rechts";
                }
                else {
                    foto += "-links";
                }
            }else {
                foto += "-koning";
            }
        }
        else {
            return "doorzichtig";
        }
        return foto;
    }
}
