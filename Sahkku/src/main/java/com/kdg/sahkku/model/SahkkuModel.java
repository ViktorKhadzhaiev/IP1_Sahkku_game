package com.kdg.sahkku.model;

import com.kdg.sahkku.dao.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Beheert de volledige speltoestand van Sáhkku.
 *
 * <p>Deze klasse is het centrale model van de applicatie. Deze bevat alle logica van de game.
 * Ze houdt de spelers, pionnen, gameInstellingen, score, beurt,
 * timer en koningstatus bij.
 *
 * <p>Daarnaast bevat deze klasse de belangrijkste spelregels,
 * zoals het valideren en uitvoeren van zetten, het bepalen van een winnaar,
 * het verwerken van computerbeurten en het opslaan of laden van spellen
 * via de databank.
 */
public class SahkkuModel {
    private Speler speler1;
    private Speler speler2;
    private Grootte bordGrootte;
    private Modus modus;
    private Moeilijkheidsgraad moeilijkheidsgraad;
    private Spel huidigSpel;
    private Dobbelsteenworp dobbelsteenworp;
    private final boolean databankBeschikbaar;
    private boolean worpBeschikbaar;
    private boolean heeftGedobbeldDezeBeurt;
    private int geselecteerdDoelRij = -1;
    private int geselecteerdDoelKolom = -1;
    private Pion geselecteerdePion;
    private Pion koning;
    private Speler koningEigenaar;
    private Beurt huidigeBeurt;
    private int laatsteBeurtTijdSpeler1;
    private int laatsteBeurtTijdSpeler2;
    private int scoreSpeler1;
    private int scoreSpeler2;
    private static final int DEFAULT_TIMER_SECONDS = 300; // 5 min
    private int totaalGespeeldeTijd;
    private boolean spelTijdActief;
    private int resterendeTimerSeconden;
    private boolean timerActief;
    private int beurtScore;

    public SahkkuModel() {
        this.dobbelsteenworp = new Dobbelsteenworp();

        DatabaseConnection connection = new DatabaseConnection();
        this.databankBeschikbaar = connection.isDatabaseBeschikbaar();

        this.worpBeschikbaar = false;
        this.heeftGedobbeldDezeBeurt = false;
        this.scoreSpeler1 = 0;
        this.scoreSpeler2 = 0;
        this.beurtScore = 0;

        this.resterendeTimerSeconden = DEFAULT_TIMER_SECONDS;
        this.timerActief = false;
    }

    /**
     * Start een nieuw Sáhkku spel met de opgegeven spelers en gameInstellingen.
     *
     * <p>Deze methode initialiseert de volledige speltoestand opnieuw. Ze:
     * <ul>
     *     <li>stelt de spelers en instellingen in,</li>
     *     <li>reset score, beurtinformatie en worpstatus,</li>
     *     <li>maakt een nieuw {@link Spel}object aan,</li>
     *     <li>initialiseert de startpionnen en de koning,</li>
     *     <li>reset eventueel de timer,</li>
     *     <li>en start de eerste beurt van de gekozen startspeler.</li>
     * </ul>
     *
     * @param speler1 de eerste speler
     * @param speler2 de tweede speler
     * @param startSpeler de speler die het spel mag beginnen
     * @param bordGrootte de gekozen bordgrootte
     * @param modus de gekozen spelmodus
     * @param moeilijkheidsgraad de gekozen moeilijkheidsgraad; kan {@code null} zijn bij een spel zonder computertegenstander
     */
    public void startNieuwSpel(Speler speler1,
                               Speler speler2,
                               Speler startSpeler,
                               Grootte bordGrootte,
                               Modus modus,
                               Moeilijkheidsgraad moeilijkheidsgraad) {

        this.speler1 = speler1;
        this.speler2 = speler2;
        if (speler1 == null || speler2 == null || startSpeler == null) {
            throw new SahkkuException("Nieuw spel kan niet gestart worden zonder geldige spelers.");
        }
        this.bordGrootte = bordGrootte;
        this.modus = modus;
        this.moeilijkheidsgraad = moeilijkheidsgraad;

        this.scoreSpeler1 = 0;
        this.scoreSpeler2 = 0;
        this.laatsteBeurtTijdSpeler1 = 0;
        this.laatsteBeurtTijdSpeler2 = 0;
        this.huidigeBeurt = null;
        this.heeftGedobbeldDezeBeurt = false;
        this.worpBeschikbaar = false;

        this.huidigSpel = new Spel();
        this.huidigSpel.setSpeler1(speler1);
        this.huidigSpel.setSpeler2(speler2);
        this.huidigSpel.setStartSpeler(startSpeler);
        this.huidigSpel.setBordGrootte(bordGrootte);
        this.huidigSpel.setModus(modus);
        this.huidigSpel.setMoeilijkheid(moeilijkheidsgraad);
        this.huidigSpel.startSpel();

        this.dobbelsteenworp = new Dobbelsteenworp();
        this.geselecteerdePion = null;
        this.koningEigenaar = null;
        resetGeselecteerdDoelvak();

        initialiseerPionnen();
        initialiseerKoning();

        resetDobbelStatusVoorNieuweBeurt();
        resetModusTimer();
        this.totaalGespeeldeTijd = 0;
        this.spelTijdActief = true;

        this.huidigSpel.setHuidigeSpeler(startSpeler);
        startNieuweBeurt();
    }

    public Spel getHuidigSpel(){return this.huidigSpel;}

    public boolean isDatabankBeschikbaar() {
        return databankBeschikbaar;
    }

    public void initialiseerPionnen() {
        this.speler1.getPionnen().clear();
        this.speler2.getPionnen().clear();

        maakStartPionnenVoorSpeler(speler1);
        maakStartPionnenVoorSpeler(speler2);
    }

    private void maakStartPionnenVoorSpeler(Speler speler) {
        int aantalPionnen = getAantalStartPionnen();

        for (int i = 0; i < aantalPionnen; i++) {
            Pion pion = new Pion();
            pion.setEigenaar(speler);
            pion.setPionType(PionType.SOLDAAT);
            pion.deactiveerPion();
            pion.setPositie(-1);
            pion.setUitSpel(false);

            if (speler == speler2) {
                pion.setLooprichting('L');
            } else {
                pion.setLooprichting('R');
            }

            speler.voegPionToe(pion);
        }
    }

    private void updatePionVakOpBasisVanPositie(Pion pion) {
        if (pion == null) {
            throw new SahkkuException("Pion mag niet null zijn.");
        }

        int[][] pad = getPadVoorPion(pion);
        int positie = pion.getPositie();

        if (positie < 0) {
            return;
        }

        if (positie >= pad.length) {
            positie = pad.length - 1;
            pion.setPositie(positie);
        }

        pion.setRij(pad[positie][0]);
        pion.setKolom(pad[positie][1]);
    }

    public Speler getSpeler1() {
        return speler1;
    }

    public Speler getSpeler2() {
        return speler2;
    }

    public Grootte getBordGrootte() {
        return bordGrootte;
    }

    public Pion getGeselecteerdePion() {
        return geselecteerdePion;
    }

    public void setGeselecteerdePion(Pion geselecteerdePion) {
        this.geselecteerdePion = geselecteerdePion;
    }

    public Pion getKoning() {
        return koning;
    }

    public Modus getModus() {
        return modus;
    }


    //methoden
    public void gooiDobbelsteen() {
        dobbelsteenworp.rolDobbelstenen();
        worpBeschikbaar = true;
        heeftGedobbeldDezeBeurt = true;
    }

    public int getLaatsteWorp() {
        return dobbelsteenworp.getWillekeurigeGetal();
    }

    public boolean selecteerPionVanHuidigeSpeler(Pion pion) {
        if (pion == null || huidigSpel == null || huidigSpel.getHuidigeSpeler() == null) {
            return false;
        }

        if (pion == koning) {
            if (koningEigenaar != huidigSpel.getHuidigeSpeler()) {
                return false;
            }

            geselecteerdePion = pion;
            return true;
        }

        if (pion.isUitSpel()) {
            return false;
        }

        if (pion.getEigenaar() != huidigSpel.getHuidigeSpeler()) {
            return false;
        }

        geselecteerdePion = pion;
        return true;
    }


    private void initialiseerKoning() {
        koning = new Pion();
        koning.setPionType(PionType.KONING);
        koning.setStatus(true);
        koning.setPositie(-1);

        koning.setRij(1);
        koning.setKolom(getAantalKolommen() / 2);
    }

    public void controleerClaimKoning(Pion pion) {
        if (pion == null || koning == null) {
            return;
        }

        if (pion == koning) {
            return;
        }

        if (!pion.isStatus()) {
            return;
        }

        if (pion.getRij() == koning.getRij() && pion.getKolom() == koning.getKolom()) {
            koningEigenaar = pion.getEigenaar();
        }
    }

    public Speler getSpelerMetKoningClaim() {
        return koningEigenaar;
    }


    public Speler bepaalWinnaar() {
        if (huidigSpel == null || huidigSpel.getModus() == null) {
            return null;
        }

        switch (huidigSpel.getModus()) {
            case VEROVERING:
                return bepaalWinnaarVerovering();
            case KINGS_QUEST:
                return bepaalWinnaarKingsQuest();
            case TIME_RUN:
                return bepaalWinnaarTimeRun();
            default:
                return null;
        }
    }

    public boolean controleerEnVerwerkWinnaar() {
        if (huidigSpel == null || huidigSpel.getModus() == null) {
            return false;
        }

        if (huidigSpel.getModus() != Modus.VEROVERING) {
            return false;
        }

        Speler winnaar = bepaalWinnaar();

        if (winnaar != null) {
            huidigSpel.setGewonnenSpeler(winnaar);
            huidigSpel.beeindigSpel();
            return true;
        }

        return false;
    }

    public void setGeselecteerdDoelRij(int geselecteerdDoelRij) {
        this.geselecteerdDoelRij = geselecteerdDoelRij;
    }

    public void setGeselecteerdDoelKolom(int geselecteerdDoelKolom) {
        this.geselecteerdDoelKolom = geselecteerdDoelKolom;
    }

    public void resetGeselecteerdDoelvak() {
        geselecteerdDoelRij = -1;
        geselecteerdDoelKolom = -1;
    }

    /**
     * Controleert of de momenteel geselecteerde zet geldig is.
     *
     * <p>Een zet is alleen geldig als:
     * <ul>
     *     <li>er een worp beschikbaar is,</li>
     *     <li>er een pion geselecteerd is,</li>
     *     <li>er een doelvak geselecteerd is,</li>
     *     <li>de geselecteerde pion van de huidige speler is,</li>
     *     <li>en de zet voldoet aan de activatie- of verplaatsingsregels.</li>
     * </ul>
     *
     * @return {@code true} als de geselecteerde zet geldig is, anders {@code false}
     */
    public boolean isGeldigeZet() {
        if (!worpBeschikbaar) {
            return false;
        }

        if (geselecteerdePion == null) {
            return false;
        }

        if (geselecteerdDoelRij < 0 || geselecteerdDoelKolom < 0) {
            return false;
        }

        if (geselecteerdePion == koning) {
            return isGeldigeKoningZet();
        }

        if (geselecteerdePion.getEigenaar() != huidigSpel.getHuidigeSpeler()) {
            return false;
        }

        if (!geselecteerdePion.isStatus()) {
            return isGeldigeActivatieZet();
        }

        return isGeldigeVerplaatsZet();
    }

    private boolean isGeldigeActivatieZet() {
        if (getLaatsteWorp() != 1) {
            return false;
        }

        int[] startVak = getVolgendStartVak(geselecteerdePion.getEigenaar());
        if (startVak == null) {
            return false;
        }

        if (geselecteerdDoelRij != startVak[0] || geselecteerdDoelKolom != startVak[1]) {
            return false;
        }

        if (getPionOpVak(geselecteerdDoelRij, geselecteerdDoelKolom, geselecteerdePion) != null) {
            return false;
        }

        return true;
    }

    private boolean isGeldigeVerplaatsZet() {
        if (getLaatsteWorp() <= 0) {
            return false;
        }

        int[][] pad = getPadVoorPion(geselecteerdePion);
        int doelPositie = berekenDoelPositieMetOverslaan(geselecteerdePion, getLaatsteWorp());

        if (doelPositie == -1) {
            return false;
        }

        int verwachteRij = pad[doelPositie][0];
        int verwachteKolom = pad[doelPositie][1];

        //omdraaien pion
        if(verwachteRij == 0 && verwachteKolom > getVolgendStartVak(speler1)[1]-1){
            geselecteerdePion.wisselLooprichting();
            if(getAantalGestartePionnen(speler1) == 0){
                verwachteRij = 1;
                verwachteKolom = getLaatsteWorp();
            }
            else {
                int mogelijkvak = getVolgendStartVak(speler1)[1]-1;
                for (int i = 0; i < getLaatsteWorp(); i++) {
                    if(verwachteKolom < mogelijkvak){
                        verwachteKolom++;
                    }else{
                        verwachteKolom--;
                    }

                    if(verwachteKolom == 0){
                        verwachteKolom = getAantalKolommen()-1;
                        verwachteRij = 1;
                    }
                }
            }
        }
        if(verwachteRij == 2 && verwachteKolom < getVolgendStartVak(speler2)[1]+1){
            geselecteerdePion.wisselLooprichting();
            if(getAantalGestartePionnen(speler2) == 0){
                verwachteRij = 1;
                verwachteKolom = getLaatsteWorp();
            }
            else {
                int mogelijkVak = getVolgendStartVak(speler2)[1]+1;
                for (int i = 0; i < getLaatsteWorp(); i++) {
                    if(verwachteKolom > mogelijkVak){
                        verwachteKolom--;
                    }else{
                        verwachteKolom++;
                    }

                    if(verwachteKolom == 0){
                        verwachteKolom = getAantalKolommen()-1;
                        verwachteRij = 1;
                    }
                }
            }
        }

        return geselecteerdDoelRij == verwachteRij && geselecteerdDoelKolom == verwachteKolom;
    }

    /**
     * Voert de geselecteerde zet uit indien die geldig is.
     *
     * <p>Bij een geldige zet wordt:
     * <ul>
     *     <li>een pion geactiveerd of verplaatst,</li>
     *     <li>de score aangepast indien nodig,</li>
     *     <li>de koningclaim gecontroleerd,</li>
     *     <li>een eventuele winnaar verwerkt,</li>
     *     <li>en de huidige worp verbruikt.</li>
     * </ul>
     *
     * @return {@code true} als de zet succesvol werd uitgevoerd, anders {@code false}
     */
    public boolean voerGeselecteerdeZetUit() {
        if (!isGeldigeZet()) {
            return false;
        }

        if (geselecteerdePion == koning) {
            voerKoningZetUit();
        } else if (!geselecteerdePion.isStatus()) {
            voerActivatieZetUit();
        } else {
            voerVerplaatsZetUit();
        }

        controleerClaimKoning(geselecteerdePion);
        controleerEnVerwerkWinnaar();
        verbruikWorp();

        return true;
    }

    private void voerActivatieZetUit() {
        int[] startVak = getVolgendStartVak(geselecteerdePion.getEigenaar());

        if (startVak == null) {
            return;
        }

        int positie = berekenPositieVanVak(geselecteerdePion, startVak[0], startVak[1]);
        if (positie == -1) {
            return;
        }

        verhoogScoreVoorPion(geselecteerdePion, 10);

        geselecteerdePion.activeerPion();
        geselecteerdePion.setRij(startVak[0]);
        geselecteerdePion.setKolom(startVak[1]);
        geselecteerdePion.setPositie(positie);

        updateLooprichtingOpBasisVanPad(geselecteerdePion);
    }

    private boolean staatPionOpStartVak(Pion pion) {
        if (pion == null || pion.getEigenaar() == null) {
            return false;
        }

        int[][] startVakken = getStartVakkenVoorSpeler(pion.getEigenaar());

        for (int[] vak : startVakken) {
            if (pion.getRij() == vak[0] && pion.getKolom() == vak[1]) {
                return true;
            }
        }

        return false;
    }

    private int berekenEerstePadPositieVanafStartVak(Pion pion) {
        if (pion == null) {
            return -1;
        }

        int kolom = pion.getKolom();
        int[][] pad = getPadVoorPion(pion);

        for (int i = 0; i < pad.length; i++) {
            if (pad[i][0] == 1 && pad[i][1] == kolom) {
                return i;
            }
        }

        return -1;
    }

    private int berekenPositieVanVak(Pion pion, int rij, int kolom) {
        int[][] pad = getPadVoorPion(pion);

        for (int i = 0; i < pad.length; i++) {
            if (pad[i][0] == rij && pad[i][1] == kolom) {
                return i;
            }
        }

        return -1;
    }

    private void voerVerplaatsZetUit() {
        int[][] pad = getPadVoorPion(geselecteerdePion);
        int doelPositie = berekenDoelPositieMetOverslaan(geselecteerdePion, getLaatsteWorp());

        if (doelPositie == -1) {
            return;
        }

        int doelRij = pad[doelPositie][0];
        int doelKolom = pad[doelPositie][1];

        //omdraaien pion
        if(doelRij == 0 && doelKolom > getVolgendStartVak(speler1)[1]-1){
            geselecteerdePion.wisselLooprichting();
//            if(getAantalGestartePionnen(speler1) == 0){
//                doelRij = 1;
//                doelKolom = getLaatsteWorp() - 1;
//            }
//            else {
//                int mogelijkvak = getVolgendStartVak(speler1)[1]-1;
//                for (int i = 0; i < getLaatsteWorp(); i++) {
//                    if(doelKolom < mogelijkvak){
//                        doelKolom++;
//                    }else{
//                        doelKolom--;
//                    }
//
//                    if(doelKolom == 0){
//                        doelKolom = getAantalKolommen()-1;
//                        doelRij = 1;
//                    }
//                }
//            }
//            doelPositie = berekenPositieVanVak(geselecteerdePion, doelRij, doelKolom);
        }
        if(doelRij == 2 && doelKolom < getVolgendStartVak(speler2)[1]+1){
            geselecteerdePion.wisselLooprichting();
//            if(getAantalGestartePionnen(speler2) == 0){
//                doelRij = 1;
//                doelKolom = getLaatsteWorp();
//            }
//            else {
//                int mogelijkVak = getVolgendStartVak(speler1)[1]+1;
//                for (int i = 0; i < getLaatsteWorp(); i++) {
//                    if(doelKolom > mogelijkVak){
//                        doelKolom--;
//                    }else{
//                        doelKolom++;
//                    }
//
//                    if(doelKolom == 0){
//                        doelKolom = getAantalKolommen()-1;
//                        doelRij = 1;
//                    }
//                }
//            }
//            doelPositie = berekenPositieVanVak(geselecteerdePion, doelRij, doelKolom);
        }

        Pion pionOpDoelvak = getPionOpVak(doelRij, doelKolom, geselecteerdePion);

        if (pionOpDoelvak != null
                && pionOpDoelvak.getEigenaar() != geselecteerdePion.getEigenaar()) {
            verwijderPionVanBord(pionOpDoelvak);
            verhoogScoreVoorPion(geselecteerdePion, 20);
        } else {
            verhoogScoreVoorPion(geselecteerdePion, 10);
        }

        geselecteerdePion.setPositie(doelPositie);
        updatePionVakOpBasisVanPositie(geselecteerdePion);
        updateLooprichtingOpBasisVanPad(geselecteerdePion);
    }

    private boolean isDoelvakBezetDoorEigenPion(Pion huidigePion, int doelPositie) {
        int[][] pad = getPadVoorPion(huidigePion);
        int doelRij = pad[doelPositie][0];
        int doelKolom = pad[doelPositie][1];

        Pion pionOpVak = getPionOpVak(doelRij, doelKolom, huidigePion);

        if (pionOpVak == null) {
            return false;
        }

        return pionOpVak.getEigenaar() == huidigePion.getEigenaar();
    }


    public void resetSelectieNaZet() {
        geselecteerdePion = null;
        resetGeselecteerdDoelvak();
    }

    private int[][] getPadVoorPion(Pion pion) {
        if (bordGrootte == null) {
            throw new SahkkuException("Bordgrootte is niet ingesteld.");
        }

        if (pion == null) {
            return maakPadVoorSpeler1();
        }

        if (pion.getEigenaar() == speler2) {
            return maakPadVoorSpeler2();
        }

        return maakPadVoorSpeler1();
    }

    private Pion getPionOpVak(int rij, int kolom, Pion huidigePion) {
        for (Pion pion : speler1.getPionnen()) {
           if (pion == huidigePion) {
                continue;
            }

            if (!pion.isStatus() || pion.isUitSpel()) {
                continue;
            }

            if (pion.getRij() == rij && pion.getKolom() == kolom) {
                return pion;
            }
        }

        for (Pion pion : speler2.getPionnen()) {
            if (pion == huidigePion) {
                continue;
            }

            if (!pion.isStatus() || pion.isUitSpel()) {
                continue;
            }

            if (pion.getRij() == rij && pion.getKolom() == kolom) {
                return pion;
            }
        }

        return null;
    }

    private void verwijderPionVanBord(Pion pion) {
        if (pion == null) {
            return;
        }

        pion.verslaagPion();
        pion.deactiveerPion();
        pion.setPositie(-1);
        pion.setRij(-1);
        pion.setKolom(-1);
        pion.setUitSpel(true);
    }

    public boolean heeftGedobbeldDezeBeurt() {
        return heeftGedobbeldDezeBeurt;
    }

    public void verbruikWorp() {
        worpBeschikbaar = false;
    }

    public void resetDobbelStatusVoorNieuweBeurt() {
        heeftGedobbeldDezeBeurt = false;
        worpBeschikbaar = false;
    }

    public boolean heeftHuidigeSpelerEenMogelijkeZet() {
        if (huidigSpel == null || huidigSpel.getHuidigeSpeler() == null) {
            return false;
        }

        if (!worpBeschikbaar) {
            return false;
        }

        Speler huidigeSpeler = huidigSpel.getHuidigeSpeler();

        for (Pion pion : huidigeSpeler.getPionnen()) {
            if (!pion.isStatus() && getLaatsteWorp() != 1) {
                continue;
            }

            for (int rij = 0; rij < 3; rij++) {
                for (int kolom = 0; kolom < getAantalKolommen(); kolom++) {
                    if (isZetGeldigVoorPion(pion, rij, kolom)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public int getLaatsteBeurtTijdSpeler1() {
        return laatsteBeurtTijdSpeler1;
    }

    public int getLaatsteBeurtTijdSpeler2() {
        return laatsteBeurtTijdSpeler2;
    }

    public void startNieuweBeurt() {
        if (huidigSpel == null) {
            throw new SahkkuException("Kan geen beurt starten zonder huidig spel.");
        }

        if (huidigSpel.getHuidigeSpeler() == null) {
            throw new SahkkuException("Kan geen beurt starten zonder huidige speler.");
        }

        beurtScore = 0;
        huidigeBeurt = new Beurt(huidigSpel.getHuidigeSpeler(), huidigSpel);
        huidigeBeurt.startBeurt();
    }

    public void stopEnBewaarHuidigeBeurt() {
        if (huidigeBeurt == null) {
            return;
        }

        huidigeBeurt.stopBeurt();

        Speler speler = huidigeBeurt.getHuidigeSpeler();
        if (speler == speler1) {
            laatsteBeurtTijdSpeler1 = huidigeBeurt.getDuurInSeconden();
        } else if (speler == speler2) {
            laatsteBeurtTijdSpeler2 = huidigeBeurt.getDuurInSeconden();
        }

        slaHuidigeBeurtOp();
    }

    public int getScoreSpeler1() {
        return scoreSpeler1;
    }

    public int getScoreSpeler2() {
        return scoreSpeler2;
    }

    private void verhoogScoreVoorPion(Pion pion, int punten) {
        if (pion == null || pion.getEigenaar() == null) {
            return;
        }

        beurtScore += punten;

        if (pion.getEigenaar() == speler1) {
            scoreSpeler1 += punten;
        } else if (pion.getEigenaar() == speler2) {
            scoreSpeler2 += punten;
        }
    }

    private int getAantalKolommen() {
        switch (bordGrootte) {
            case KLEIN:
                return 5;
            case NORMAAL:
                return 9;
            case GROOT:
                return 15;
            default:
                return 9;
        }
    }

    private int[][] maakPadVoorSpeler1() {
        int kolommen = getAantalKolommen();
        List<int[]> pad = new ArrayList<>();

        // bovenste rij: van rechts naar links
        for (int kolom = kolommen - 1; kolom >= 0; kolom--) {
            pad.add(new int[]{0, kolom});
        }

        // middenrij: van links naar rechts
        for (int kolom = 0; kolom < kolommen; kolom++) {
            pad.add(new int[]{1, kolom});
        }

        // onderste rij: van rechts naar links
        for (int kolom = kolommen - 1; kolom >= 0; kolom--) {
            pad.add(new int[]{2, kolom});
        }

        // onderste opnieuw: van links naar rechts maar start vanaf 1 (anders 0 vak dubbel in array)
        for (int kolom = 1; kolom < kolommen; kolom++) {
            pad.add(new int[]{2, kolom});
        }

        // middenrij opnieuw: van rechts naar links
        for (int kolom = kolommen - 1; kolom >= 0; kolom--) {
            pad.add(new int[]{1, kolom});
        }

        // bovenste rij opnieuw: van links naar rechts, maar laatste vak niet (is eerste vak van array bij reset)
        for (int kolom = 0; kolom < kolommen - 1; kolom++) {
            pad.add(new int[]{0, kolom});
        }

        return pad.toArray(new int[0][0]);
    }

    private int[][] maakPadVoorSpeler2() {
        int kolommen = getAantalKolommen();
        List<int[]> pad = new ArrayList<>();

        //onderste: links naar rechts
        for (int kolom = 0; kolom < kolommen; kolom++) {
            pad.add(new int[]{2, kolom});
        }
        //middenrij: rechts naar links
        for (int kolom = kolommen - 1; kolom >= 0; kolom--) {
            pad.add(new int[]{1, kolom});
        }
        //bovenste: links naar rechts
        for (int kolom = 0; kolom < kolommen; kolom++) {
            pad.add(new int[]{0, kolom});
        }
        //bovenste opnieuw: rechts naar links, extra -1 om vak niet dubbel te hebben
        for (int kolom = kolommen - 2; kolom >= 0; kolom--) {
            pad.add(new int[]{0, kolom});
        }
        //midden opnieuw: links naar rechts
        for (int kolom = 0; kolom < kolommen; kolom++) {
            pad.add(new int[]{1, kolom});
        }
        //onderste opnieuw: rechts naar links, maar laatste vak niet want is eerste vak bij reset array
        for (int kolom = kolommen - 1; kolom >= 1; kolom--) {
            pad.add(new int[]{2, kolom});
        }

        return pad.toArray(new int[0][0]);
    }

    private boolean heeftSpelerNogSoldaten(Speler speler) {
        if (speler == null) {
            return false;
        }

        for (Pion pion : speler.getPionnen()) {
            if (pion.getPionType() == PionType.SOLDAAT && !pion.isUitSpel()) {
                return true;
            }
        }

        return false;
    }


    private Speler bepaalWinnaarVerovering() {
        boolean speler1HeeftNogSoldaten = heeftSpelerNogSoldaten(speler1);
        boolean speler2HeeftNogSoldaten = heeftSpelerNogSoldaten(speler2);

        if (!speler1HeeftNogSoldaten && speler2HeeftNogSoldaten) {
            return speler2;
        }

        if (!speler2HeeftNogSoldaten && speler1HeeftNogSoldaten) {
            return speler1;
        }

        return null;
    }

    private Speler bepaalWinnaarKingsQuest() {
        return getSpelerMetKoningClaim();
    }

    private Speler bepaalWinnaarTimeRun() {
        if (scoreSpeler1 > scoreSpeler2) {
            return speler1;
        }

        if (scoreSpeler2 > scoreSpeler1) {
            return speler2;
        }

        return null;
    }

    public boolean isTimerModus() {
        return modus == Modus.KINGS_QUEST || modus == Modus.TIME_RUN;
    }

    public void resetModusTimer() {
        if (isTimerModus()) {
            resterendeTimerSeconden = DEFAULT_TIMER_SECONDS;
            timerActief = true;
        } else {
            resterendeTimerSeconden = 0;
            timerActief = false;
        }
    }

    public void tickModusTimer() {
        if (!timerActief) {
            return;
        }

        if (resterendeTimerSeconden > 0) {
            resterendeTimerSeconden--;
        }

        if (resterendeTimerSeconden <= 0) {
            resterendeTimerSeconden = 0;
            timerActief = false;
        }
    }

    public boolean isTimerVerlopen() {
        return resterendeTimerSeconden <= 0;
    }

    public int getResterendeTimerSeconden() {
        return resterendeTimerSeconden;
    }

    public void verwerkTimerEinde() {
        if (huidigSpel == null || !isTimerVerlopen()) {
            return;
        }

        Speler winnaar = bepaalWinnaar();
        huidigSpel.setGewonnenSpeler(winnaar);
        huidigSpel.beeindigSpel();
    }

    public void tickGespeeldeTijd() {
        if (spelTijdActief) {
            totaalGespeeldeTijd++;
        }
    }

    public int getTotaalGespeeldeTijd() {
        return totaalGespeeldeTijd;
    }

    public void pauzeerGespeeldeTijd() {
        spelTijdActief = false;
    }

    public void hervatGespeeldeTijd() {
        spelTijdActief = true;
    }


    // implementatie na de feedback na sprint2
    public String valideerSpelStart(
            String naamSpeler1,
            String naamSpeler2,
            boolean tegenComputer,
            boolean startSpelerGekozen,
            boolean bordGrootteGekozen,
            boolean gameModusGekozen,
            boolean moeilijkheidGekozen
    ) {
        if (naamSpeler1 == null || naamSpeler1.trim().isEmpty()) {
            return "Naam van speler 1 mag niet leeg zijn!";
        }

        if (!tegenComputer && (naamSpeler2 == null || naamSpeler2.trim().isEmpty())) {
            return "Naam van speler 2 mag niet leeg zijn!";
        }

        if (!startSpelerGekozen) {
            return "Kies een startspeler!";
        }

        if (!bordGrootteGekozen) {
            return "Kies een bordgrootte!";
        }

        if (!gameModusGekozen) {
            return "Kies een gamemodus!";
        }

        if (tegenComputer && !moeilijkheidGekozen) {
            return "Kies een moeilijkheid!";
        }

        if (!tegenComputer && naamSpeler1.trim().equalsIgnoreCase(naamSpeler2.trim())) {
            return "Speler 1 en speler 2 mogen niet dezelfde naam hebben!";
        }

        return null;
    }

    /**
     * Start een nieuw spel op basis van de gekozen gameInstellingen.
     *
     * <p>Deze methode maakt of hergebruikt spelers, bepaalt de gekozen gameInstellingen,
     * start het nieuwe spel en slaat het indien mogelijk ook meteen op in de databank.
     *
     * @param naamSpeler1 de ingevoerde naam van speler 1
     * @param naamSpeler2 de ingevoerde naam van speler 2 of de computertegenstander
     * @param tegenComputer geeft aan of speler 2 een computer is
     * @param startSpelerIndex index van de gekozen startspeler
     * @param bordGrootteIndex index van de gekozen bordgrootte
     * @param gameModusIndex index van de gekozen spelmodus
     * @param moeilijkheidIndex index van de gekozen moeilijkheidsgraad
     */
    public void startNieuwSpelVanuitInstellingen(
            String naamSpeler1,
            String naamSpeler2,
            boolean tegenComputer,
            int startSpelerIndex,
            int bordGrootteIndex,
            int gameModusIndex,
            int moeilijkheidIndex
    ) {
        Speler speler1;
        Speler speler2;

        if (isDatabankBeschikbaar()) {
            SpelerDAO spelerDAO = new SpelerDAO();

            speler1 = spelerDAO.findOrCreate(formatteerNaam(naamSpeler1), SpelerType.MENS);
            if (speler1 == null) {
                speler1 = maakSpeler1(naamSpeler1);
            }

            if (tegenComputer) {
                speler2 = spelerDAO.findOrCreate("Computer", SpelerType.COMPUTER);
                if (speler2 == null) {
                    speler2 = maakSpeler2(naamSpeler2, true, moeilijkheidIndex);
                }
                speler2.setMoeillikheidsgraad(bepaalMoeilijkheid(moeilijkheidIndex));
            } else {
                speler2 = spelerDAO.findOrCreate(formatteerNaam(naamSpeler2), SpelerType.MENS);
                if (speler2 == null) {
                    speler2 = maakSpeler2(naamSpeler2, false, moeilijkheidIndex);
                }
            }
        } else {
            speler1 = maakSpeler1(naamSpeler1);
            speler2 = maakSpeler2(naamSpeler2, tegenComputer, moeilijkheidIndex);
        }

        Speler startSpeler = bepaalStartSpeler(startSpelerIndex, speler1, speler2);
        Grootte bordGrootte = bepaalBordGrootte(bordGrootteIndex);
        Modus modus = bepaalModus(gameModusIndex);
        Moeilijkheidsgraad moeilijkheid = tegenComputer
                ? bepaalMoeilijkheid(moeilijkheidIndex)
                : null;

        startNieuwSpel(speler1, speler2, startSpeler, bordGrootte, modus, moeilijkheid);

        if (isDatabankBeschikbaar()) {
            this.huidigSpel.setDatum(java.time.LocalDate.now());
            this.huidigSpel.setSpelTijd(java.time.LocalTime.now());

            SpelDAO spelDAO = new SpelDAO();
            spelDAO.create(this.huidigSpel, getLaatsteWorp(), getResterendeTimerSeconden());

            slaSpelerSpelInfoOpBijNieuweGame();
            slaSpelPionnenOpBijNieuweGame();
        }
    }

    private Grootte bepaalBordGrootte(int bordGrootteIndex) {
        switch (bordGrootteIndex) {
            case 1:
                return Grootte.GROOT;
            case 2:
                return Grootte.NORMAAL;
            default:
                return Grootte.KLEIN;
        }
    }

    private Modus bepaalModus(int gameModusIndex) {
        switch (gameModusIndex) {
            case 1:
                return Modus.VEROVERING;
            case 2:
                return Modus.KINGS_QUEST;
            default:
                return Modus.TIME_RUN;
        }
    }

    private Moeilijkheidsgraad bepaalMoeilijkheid(int moeilijkheidIndex) {
        switch (moeilijkheidIndex) {
            case 1:
                return Moeilijkheidsgraad.MAKKELIJK;
            case 2:
                return Moeilijkheidsgraad.NORMAAL;
            default:
                return Moeilijkheidsgraad.MOEILIJK;
        }
    }

    private Speler maakSpeler1(String naamSpeler1) {
        String spelerNaam1 = formatteerNaam(naamSpeler1);

        Speler speler = new Speler(spelerNaam1);
        speler.setSpelerType(SpelerType.MENS);
        return speler;
    }

    private Speler maakSpeler2(String naamSpeler2, boolean tegenComputer, int moeilijkheidIndex) {
        Speler speler;

        if (tegenComputer) {
            speler = new Speler("Computer");
            speler.setSpelerType(SpelerType.COMPUTER);
            speler.setMoeillikheidsgraad(bepaalMoeilijkheid(moeilijkheidIndex));
        } else {
            String spelerNaam2 = formatteerNaam(naamSpeler2);

            speler = new Speler(spelerNaam2);
            speler.setSpelerType(SpelerType.MENS);
        }

        return speler;
    }

    private String formatteerNaam(String naam) {
        String tekst = naam.trim();
        return tekst.substring(0, 1).toUpperCase() + tekst.substring(1).toLowerCase();
    }

    private Speler bepaalStartSpeler(int startSpelerIndex, Speler speler1, Speler speler2) {
        if (startSpelerIndex == 1) {
            return speler1;
        }
        return speler2;
    }

    public boolean isDobbelKnopSpeler1Actief() {
        return huidigSpel != null
                && huidigSpel.isGestart()
                && huidigSpel.getHuidigeSpeler() == speler1;
    }

    public boolean isDobbelKnopSpeler2Actief() {
        if (speler2 != null && speler2.getSpelerType() == SpelerType.COMPUTER) {
            return false;
        }

        return huidigSpel != null
                && huidigSpel.isGestart()
                && huidigSpel.getHuidigeSpeler() == speler2;
    }

    public boolean isHuidigeSpelerComputer() {
        return huidigSpel != null
                && huidigSpel.getHuidigeSpeler() != null
                && huidigSpel.getHuidigeSpeler().getSpelerType() == SpelerType.COMPUTER;
    }

    public String getNaamHuidigeSpeler() {
        if (huidigSpel == null || huidigSpel.getHuidigeSpeler() == null) {
            return "";
        }
        return huidigSpel.getHuidigeSpeler().getSpelerNaam();
    }

    public boolean heeftWinnaar() {
        return huidigSpel != null && huidigSpel.getGewonnenSpeler() != null;
    }

    public String getKoningStatusTekst() {
        Speler spelerMetClaim = getSpelerMetKoningClaim();

        if (spelerMetClaim == null) {
            return "Koning: niemand";
        }

        return "Koning: " + spelerMetClaim.getSpelerNaam();
    }

    public boolean isGelijkspelTimeRun() {
        return modus == Modus.TIME_RUN
                && isTimerVerlopen()
                && huidigSpel != null
                && huidigSpel.getGewonnenSpeler() == null;
    }

    public String getWinnaarTekst() {
        if (huidigSpel == null || huidigSpel.isGestart()) {
            return "Spel bezig";
        }

        if (isGelijkspelTimeRun()) {
            return "Gelijkspel";
        }

        if (huidigSpel.getGewonnenSpeler() != null) {
            return "Winnaar: " + huidigSpel.getGewonnenSpeler().getSpelerNaam();
        }

        return "Geen winnaar";
    }

    // statistiek scherm
    public java.util.List<String> getAlleSpelerNamen() {
        SpelerDAO spelerDAO = new SpelerDAO();
        return spelerDAO.findAllSpelerNamen();
    }

    public String[] getStatistiekVeroveringTeksten(String spelerNaam) {
        StatistiekDAO statistiekDAO = new StatistiekDAO();
        return statistiekDAO.getStatistiekTekstenVoorSpelerEnModus(spelerNaam, Modus.VEROVERING.name());
    }

    public String[] getStatistiekKingsQuestTeksten(String spelerNaam) {
        StatistiekDAO statistiekDAO = new StatistiekDAO();
        return statistiekDAO.getStatistiekTekstenVoorSpelerEnModus(spelerNaam, Modus.KINGS_QUEST.name());
    }

    public String[] getStatistiekTimeRunTeksten(String spelerNaam) {
        StatistiekDAO statistiekDAO = new StatistiekDAO();
        return statistiekDAO.getStatistiekTekstenVoorSpelerEnModus(spelerNaam, Modus.TIME_RUN.name());
    }

    /**
     * Verwerkt automatisch de beurt van de computertegenstander.
     *
     * <p>De computer gooit eerst de dobbelsteen en kiest daarna een zet
     * op basis van de ingestelde moeilijkheidsgraad.
     *
     * <p>Afhankelijk van het niveau kan de computer onder andere:
     * <ul>
     *     <li>een winnende zet uitvoeren,</li>
     *     <li>een pion van de tegenstander slaan,</li>
     *     <li>de koning claimen of gebruiken,</li>
     *     <li>een nieuwe pion activeren bij een worp van 1,</li>
     *     <li>of een gewone geldige zet uitvoeren.</li>
     * </ul>
     *
     * <p>Als er geen geldige zet mogelijk is, slaat de computer zijn beurt over.
     *
     * @return {@code true} als de computerbeurt verwerkt werd, anders {@code false}
     */
    public boolean verwerkComputerBeurt() {
        if (huidigSpel == null || !huidigSpel.isGestart() || !isHuidigeSpelerComputer()) {
            return false;
        }

        if (heeftGedobbeldDezeBeurt()) {
            return false;
        }

        gooiDobbelsteen();

        if (moeilijkheidsgraad == null) {
            return verwerkMakkelijkeComputerBeurt();
        }

        switch (moeilijkheidsgraad) {
            case MAKKELIJK:
                return verwerkMakkelijkeComputerBeurt();
            case NORMAAL:
                return verwerkNormaleComputerBeurt();
            case MOEILIJK:
                return verwerkMoeilijkeComputerBeurt();
            default:
                return verwerkMakkelijkeComputerBeurt();
        }
    }

    private boolean verwerkMakkelijkeComputerBeurt() {
        if (magComputerKoningGebruiken() && Math.random() < 0.15) {
            if (probeerComputerKoningZet()) {
                beurtAfrondenNaComputerZet();
                return true;
            }
        }

        if (getLaatsteWorp() == 1 && probeerActivatieZet()) {
            beurtAfrondenNaComputerZet();
            return true;
        }

        if (probeerEersteGewoneGeldigeZet()) {
            beurtAfrondenNaComputerZet();
            return true;
        }

        beurtOverslaanComputer();
        return true;
    }

    private boolean verwerkNormaleComputerBeurt() {
        if (probeerSlaZet()) {
            beurtAfrondenNaComputerZet();
            return true;
        }

        if (probeerKoningClaimZet()) {
            beurtAfrondenNaComputerZet();
            return true;
        }

        if (magComputerKoningGebruiken() && Math.random() < 0.25) {
            if (probeerComputerKoningZet()) {
                beurtAfrondenNaComputerZet();
                return true;
            }
        }

        if (getLaatsteWorp() == 1 && probeerActivatieZet()) {
            beurtAfrondenNaComputerZet();
            return true;
        }

        if (probeerEersteGewoneGeldigeZet()) {
            beurtAfrondenNaComputerZet();
            return true;
        }

        beurtOverslaanComputer();
        return true;
    }

    private boolean verwerkMoeilijkeComputerBeurt() {
        // als de computer meteen kan winnen, doet hij dat direct
        if (probeerWinnendeZet()) {
            beurtAfrondenNaComputerZet();
            return true;
        }

        // als de computer een pion van de tegenstander kan slaan,
        // kiest hij die zet
        if (probeerSlaZet()) {
            beurtAfrondenNaComputerZet();
            return true;
        }

        // als de computer de koning kan claimen,
        // doet hij dat vóór een gewone zet
        if (probeerKoningClaimZet()) {
            beurtAfrondenNaComputerZet();
            return true;
        }

        // als de computer al de koning bestuurt,
        // probeert hij de koning actief te gebruiken
        if (magComputerKoningGebruiken()) {
            if (probeerComputerKoningZet()) {
                beurtAfrondenNaComputerZet();
                return true;
            }
        }

        // bij een worp van 1 probeert de computer
        // eerst een nieuwe pion in het spel te brengen
        if (getLaatsteWorp() == 1 && probeerActivatieZet()) {
            beurtAfrondenNaComputerZet();
            return true;
        }

        // als geen sterkere strategie mogelijk is,
        // kiest de computer een normale geldige zet
        if (probeerEersteGewoneGeldigeZet()) {
            beurtAfrondenNaComputerZet();
            return true;
        }

        // als echt geen enkele zet mogelijk is,
        // wordt de beurt overgeslagen
        beurtOverslaanComputer();
        return true;
    }

    private void beurtOverslaanComputer() {
        huidigSpel.wisselVanSpeler();
        resetDobbelStatusVoorNieuweBeurt();
        startNieuweBeurt();
        resetSelectieNaZet();
    }

    private boolean probeerActivatieZet() {
        Pion teActiveren = zoekEersteInactievePionVanHuidigeSpeler();

        if (teActiveren == null) {
            return false;
        }

        int[] startVak = getVolgendStartVak(huidigSpel.getHuidigeSpeler());
        if (startVak == null) {
            return false;
        }

        geselecteerdePion = teActiveren;
        geselecteerdDoelRij = startVak[0];
        geselecteerdDoelKolom = startVak[1];

        return voerGeselecteerdeZetUit();
    }

    private boolean probeerEersteGewoneGeldigeZet() {
        for (Pion pion : huidigSpel.getHuidigeSpeler().getPionnen()) {
            if (!pion.isStatus() || pion.isUitSpel()) {
                continue;
            }

            int doelPositie = berekenDoelPositieMetOverslaan(pion, getLaatsteWorp());
            if (doelPositie == -1) {
                continue;
            }

            int[][] pad = getPadVoorPion(pion);

            geselecteerdePion = pion;
            geselecteerdDoelRij = pad[doelPositie][0];
            geselecteerdDoelKolom = pad[doelPositie][1];

            if (voerGeselecteerdeZetUit()) {
                return true;
            }
        }

        return false;
    }

    private boolean probeerSlaZet() {
        for (Pion pion : huidigSpel.getHuidigeSpeler().getPionnen()) {
            if (!pion.isStatus() || pion.isUitSpel()) {
                continue;
            }

            int doelPositie = berekenDoelPositieMetOverslaan(pion, getLaatsteWorp());
            if (doelPositie == -1) {
                continue;
            }

            int[][] pad = getPadVoorPion(pion);
            int doelRij = pad[doelPositie][0];
            int doelKolom = pad[doelPositie][1];

            Pion pionOpDoelvak = getPionOpVak(doelRij, doelKolom, pion);

            if (pionOpDoelvak != null && pionOpDoelvak.getEigenaar() != pion.getEigenaar()) {
                geselecteerdePion = pion;
                geselecteerdDoelRij = doelRij;
                geselecteerdDoelKolom = doelKolom;

                if (voerGeselecteerdeZetUit()) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean probeerKoningClaimZet() {
        if (koning == null) {
            return false;
        }

        for (Pion pion : huidigSpel.getHuidigeSpeler().getPionnen()) {
            if (!pion.isStatus() || pion.isUitSpel()) {
                continue;
            }

            int doelPositie = berekenDoelPositieMetOverslaan(pion, getLaatsteWorp());
            if (doelPositie == -1) {
                continue;
            }

            int[][] pad = getPadVoorPion(pion);
            int doelRij = pad[doelPositie][0];
            int doelKolom = pad[doelPositie][1];

            if (doelRij == koning.getRij() && doelKolom == koning.getKolom()) {
                geselecteerdePion = pion;
                geselecteerdDoelRij = doelRij;
                geselecteerdDoelKolom = doelKolom;

                if (voerGeselecteerdeZetUit()) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean probeerWinnendeZet() {
        if (modus != Modus.VEROVERING) {
            return false;
        }

        // controleer voor elke actieve pion of de computer
        // met deze zet de laatste vijandelijke pion kan slaan
        for (Pion pion : huidigSpel.getHuidigeSpeler().getPionnen()) {
            if (!pion.isStatus() || pion.isUitSpel()) {
                continue;
            }

            int doelPositie = berekenDoelPositieMetOverslaan(pion, getLaatsteWorp());
            if (doelPositie == -1) {
                continue;
            }

            int[][] pad = getPadVoorPion(pion);
            int doelRij = pad[doelPositie][0];
            int doelKolom = pad[doelPositie][1];

            Pion pionOpDoelvak = getPionOpVak(doelRij, doelKolom, pion);

            if (pionOpDoelvak != null && pionOpDoelvak.getEigenaar() != pion.getEigenaar()) {
                if (isLaatsteVijandelijkePion(pionOpDoelvak.getEigenaar())) {
                    geselecteerdePion = pion;
                    geselecteerdDoelRij = doelRij;
                    geselecteerdDoelKolom = doelKolom;

                    if (voerGeselecteerdeZetUit()) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private boolean isLaatsteVijandelijkePion(Speler speler) {
        int aantal = 0;

        for (Pion pion : speler.getPionnen()) {
            if (!pion.isUitSpel()) {
                aantal++;
            }
        }

        // als er nog maar 1 pion over is, dan is slaan van die pion
        // meteen een winnende zet
        return aantal == 1;
    }

    private void beurtAfrondenNaComputerZet() {
        stopEnBewaarHuidigeBeurt();

        if (huidigSpel.isGestart() && huidigSpel.getGewonnenSpeler() == null) {
            huidigSpel.wisselVanSpeler();
            resetDobbelStatusVoorNieuweBeurt();
            startNieuweBeurt();
        }

        resetSelectieNaZet();
    }

    private Pion zoekEersteInactievePionVanHuidigeSpeler() {
        for (Pion pion : huidigSpel.getHuidigeSpeler().getPionnen()) {
            if (!pion.isStatus() && !pion.isUitSpel()) {
                return pion;
            }
        }
        return null;
    }

    private void updateLooprichtingOpBasisVanPad(Pion pion) {
        if (pion == null || pion.getPositie() < 0) {
            return;
        }

        int[][] pad = getPadVoorPion(pion);
        int positie = pion.getPositie();

        if (positie >= pad.length - 1) {
            return;
        }

        int huidigeKolom = pad[positie][1];
        int volgendeKolom = pad[positie + 1][1];

        if (volgendeKolom > huidigeKolom) {
            pion.setLooprichting('R');
        } else if (volgendeKolom < huidigeKolom) {
            pion.setLooprichting('L');
        }
    }

    private boolean isOnbeschikbarePlaats(List<int[]> onbeschikbarePlaatsen, int[] plaats) {
        return onbeschikbarePlaatsen.stream().anyMatch(arr-> Arrays.equals(arr, plaats));
    }

    private int berekenDoelPositieMetOverslaan(Pion pion, int aantalStappen) {
        if (pion == null || aantalStappen <= 0) {
            return -1;
        }

        int[][] pad = getPadVoorPion(pion);
        int huidigePositie;

        if (staatPionOpStartVak(pion) && pion.getPositie() == -1) {
            huidigePositie = berekenEerstePadPositieVanafStartVak(pion) - 1;
        } else {
            huidigePositie = pion.getPositie();
        }

        if (huidigePositie < -1) {
            return -1;
        }

        int doelPositie = huidigePositie;
        List<int[]> onbeschikbarePlaatsen = berekenOnbeschikbarePlaatsen();
        boolean onbeschikbarePlaatsenGevonden = false;
        for (int i = 0; i < aantalStappen; i++) {
            doelPositie++;

            int[] doelvak = pad[doelPositie];
            while(isOnbeschikbarePlaats(onbeschikbarePlaatsen, doelvak) || isDoelvakBezetDoorEigenPion(pion, doelPositie)) {
                doelPositie++;
                onbeschikbarePlaatsenGevonden = true;
                if (doelPositie >= pad.length) {
                    doelPositie = 0;
                }

                doelvak = pad[doelPositie];
            }

            if(onbeschikbarePlaatsenGevonden) {
                doelPositie++; // we zitten nu terug op de oorspronkelijke positie maar moeten de stap van de worp nog bijtellen.
                onbeschikbarePlaatsenGevonden = false;
            }
        }

        if (doelPositie == huidigePositie) {
            return -1;
        }

        return doelPositie;
    }

    private List<int[]> berekenOnbeschikbarePlaatsen() {
        List<int[]> onbeschikbareKolommen = new ArrayList<>();
        int aantalOnbeschikbaarOpRij0 = getAantalStartPionnen() - getAantalGestartePionnen(getSpeler1());
        int aantalOnbeschikbaarOpRij2 = getAantalStartPionnen() - getAantalGestartePionnen(getSpeler2());

        for(int kolom = getAantalKolommen() - aantalOnbeschikbaarOpRij0; kolom < getAantalKolommen(); kolom++) {
            onbeschikbareKolommen.add(new int[]{0, kolom});
        }
        for(int kolom = 0; kolom < aantalOnbeschikbaarOpRij2; kolom++) {
            onbeschikbareKolommen.add(new int[] {2, kolom});
        }

        return onbeschikbareKolommen;
    }

    private boolean isZetGeldigVoorPion(Pion pion, int rij, int kolom) {
        Pion oudePion = geselecteerdePion;
        int oudeRij = geselecteerdDoelRij;
        int oudeKolom = geselecteerdDoelKolom;

        geselecteerdePion = pion;
        geselecteerdDoelRij = rij;
        geselecteerdDoelKolom = kolom;

        boolean geldig = isGeldigeZet();

        geselecteerdePion = oudePion;
        geselecteerdDoelRij = oudeRij;
        geselecteerdDoelKolom = oudeKolom;

        return geldig;
    }

    private boolean magComputerKoningGebruiken() {
        return koning != null
                && koningEigenaar != null
                && huidigSpel != null
                && huidigSpel.getHuidigeSpeler() == koningEigenaar
                && huidigSpel.getHuidigeSpeler().getSpelerType() == SpelerType.COMPUTER;
    }

    private boolean probeerComputerKoningZet() {
        if (!magComputerKoningGebruiken()) {
            return false;
        }

        int worp = getLaatsteWorp();

        for (int rij = 0; rij < 3; rij++) {
            for (int kolom = 0; kolom < getAantalKolommen(); kolom++) {
                geselecteerdePion = koning;
                geselecteerdDoelRij = rij;
                geselecteerdDoelKolom = kolom;

                if (isGeldigeKoningZet()) {
                    voerKoningZetUit();
                    return true;
                }
            }
        }

        return false;
    }


    // DB koppeling met de code
    private void slaSpelerSpelInfoOpBijNieuweGame() {
        if (huidigSpel == null || huidigSpel.getSpelId() <= 0) {
            return;
        }

        SpelerSpelInfoDAO spelerSpelInfoDAO = new SpelerSpelInfoDAO();

        spelerSpelInfoDAO.create(
                huidigSpel.getSpelId(),
                speler1.getSpelerId(),
                Gender.MANNEN.name(),
                0,
                0
        );

        spelerSpelInfoDAO.create(
                huidigSpel.getSpelId(),
                speler2.getSpelerId(),
                Gender.VROUWEN.name(),
                0,
                0
        );
    }

    private void slaSpelPionnenOpBijNieuweGame() {
        if (this.huidigSpel == null || this.huidigSpel.getSpelId() <= 0) {
            return;
        }

        slaSpelPionnenOp();
    }

    public void slaSpelPionnenOp() {
        if (!isDatabankBeschikbaar()) {
            return;
        }

        if (huidigSpel == null || huidigSpel.getSpelId() <= 0) {
            return;
        }

        if (speler1 == null || speler2 == null || koning == null) {
            return;
        }

        if (speler1.getSpelerId() <= 0 || speler2.getSpelerId() <= 0) {
            return;
        }

        PionDAO pionDAO = new PionDAO();
        List<Object[]> pionStates = new ArrayList<>();

        voegPionStatesToeVanSpeler(pionStates, speler1, Gender.MANNEN.name());
        voegPionStatesToeVanSpeler(pionStates, speler2, Gender.VROUWEN.name());

        Integer koningSpelerId = null;
        if (koningEigenaar != null) {
            koningSpelerId = koningEigenaar.getSpelerId();
        }

        // de koning opslagen in game state
        pionStates.add(new Object[]{
                koningSpelerId,              // speler_id
                -1,                          // pion_index
                PionType.KONING.name(),      // pion_type
                null,                        // looprichting_pion
                null,                        // gender_pion
                koning.getRij(),             // bord_rij
                koning.getKolom(),           // bord_kolom
                null,                        // positie_op_pad
                true,                        // is_actief
                false,                       // is_uit_spel
                false,                       // bestuurt_koning
                false                        // verslagen
        });

        pionDAO.vervangAllePionnenVanSpel(huidigSpel.getSpelId(), pionStates);
    }

    private void voegPionStatesToeVanSpeler(List<Object[]> pionStates,
                                            Speler speler,
                                            String spelerGender) {
        for (int i = 0; i < speler.getPionnen().size(); i++) {
            Pion pion = speler.getPionnen().get(i);

            Integer bordRij = pion.isStatus() ? pion.getRij() : null;
            Integer bordKolom = pion.isStatus() ? pion.getKolom() : null;
            Integer positieOpPad = pion.getPositie() >= 0 ? pion.getPositie() : null;

            pionStates.add(new Object[]{
                    speler.getSpelerId(),
                    i,
                    pion.getPionType().name(),
                    String.valueOf(pion.getLooprichting()),
                    spelerGender,
                    bordRij,
                    bordKolom,
                    positieOpPad,
                    pion.isStatus(),
                    pion.isUitSpel(),
                    pion.isBestuurtKoning(),
                    pion.getVerslagen()
            });
        }
    }

    private void slaHuidigeSpelStatusOp(String spelStatus) {
        if (huidigSpel == null || huidigSpel.getSpelId() <= 0) {
            return;
        }

        SpelDAO spelDAO = new SpelDAO();

        Integer huidigeSpelerId = null;
        if (huidigSpel.getHuidigeSpeler() != null) {
            huidigeSpelerId = huidigSpel.getHuidigeSpeler().getSpelerId();
        }

        Integer gewonnenSpelerId = null;
        if (huidigSpel.getGewonnenSpeler() != null) {
            gewonnenSpelerId = huidigSpel.getGewonnenSpeler().getSpelerId();
        }

        spelDAO.updateSpelStatus(
                huidigSpel.getSpelId(),
                spelStatus,
                huidigeSpelerId,
                getLaatsteWorp(),
                getResterendeTimerSeconden(),
                gewonnenSpelerId
        );

        slaSpelPionnenOp();
        updateSpelerSpelInfo();
    }

    private void updateSpelerSpelInfo() {
        if (!isDatabankBeschikbaar()) {
            return;
        }

        if (huidigSpel == null || huidigSpel.getSpelId() <= 0) {
            return;
        }

        SpelerSpelInfoDAO dao = new SpelerSpelInfoDAO();

        dao.update(
                huidigSpel.getSpelId(),
                speler1.getSpelerId(),
                Gender.MANNEN.name(),
                scoreSpeler1,
                getTotaalGespeeldeTijd()
        );

        dao.update(
                huidigSpel.getSpelId(),
                speler2.getSpelerId(),
                Gender.VROUWEN.name(),
                scoreSpeler2,
                getTotaalGespeeldeTijd()
        );
    }

    public void voltooiHuidigSpel() {
        if (!isDatabankBeschikbaar()) {
            return;
        }

        if (huidigSpel == null || huidigSpel.getSpelId() <= 0) {
            return;
        }

        stopEnBewaarHuidigeBeurt();
        slaHuidigeSpelStatusOp("VOLTOOID");
    }

    /**
     * Laadt een opgeslagen spel uit de databank.
     *
     * <p>Deze methode haalt een gepauzeerd spel op met het gegeven spelId.
     * Ze zet daarna alle belangrijke spelgegevens terug juist, zoals:
     * de spelers, de pionnen, de score, de timer en wie aan de beurt is.
     *
     * <p>Als de databank niet werkt of de gegevens niet volledig zijn,
     * dan wordt het spel niet geladen.
     *
     * @param spelId het ID van het spel
     * @return true als het spel geladen is, anders false
     */
    public boolean laadOpgeslagenSpel(int spelId) {
        if (spelId <= 0) {
            throw new IllegalArgumentException("spelId moet groter zijn dan 0");
        }

        if (!isDatabankBeschikbaar()) {
            return false;
        }

        SpelDAO spelDAO = new SpelDAO();
        SpelerDAO spelerDAO = new SpelerDAO();
        SpelerSpelInfoDAO spelerSpelInfoDAO = new SpelerSpelInfoDAO();
        PionDAO pionDAO = new PionDAO();

        Spel opgeslagenSpel = spelDAO.findById(spelId);
        if (opgeslagenSpel == null) {
            return false;
        }

        int startSpelerId = spelDAO.getStartSpelerId(spelId);
        int huidigeSpelerId = spelDAO.getHuidigeSpelerId(spelId);

        if (startSpelerId <= 0 || huidigeSpelerId <= 0) {
            return false;
        }

        List<Object[]> pionStates = pionDAO.findBySpelId(spelId);
        if (pionStates == null || pionStates.isEmpty()) {
            return false;
        }

        int speler1Id = spelerSpelInfoDAO.findSpelerIdBySpelIdEnGender(spelId, Gender.MANNEN.name());
        int speler2Id = spelerSpelInfoDAO.findSpelerIdBySpelIdEnGender(spelId, Gender.VROUWEN.name());

        if (speler1Id <= 0 || speler2Id <= 0) {
            return false;
        }

        Speler geladenSpeler1 = spelerDAO.findById(speler1Id);
        Speler geladenSpeler2 = spelerDAO.findById(speler2Id);

        if (geladenSpeler1 == null || geladenSpeler2 == null) {
            return false;
        }

        geladenSpeler1.getPionnen().clear();
        geladenSpeler2.getPionnen().clear();

        this.speler1 = geladenSpeler1;
        this.speler2 = geladenSpeler2;
        this.huidigSpel = opgeslagenSpel;
        this.bordGrootte = opgeslagenSpel.getBordGrootte();
        this.modus = opgeslagenSpel.getModus();
        this.moeilijkheidsgraad = opgeslagenSpel.getMoeilijkheid();

        Speler echteStartSpeler;
        if (geladenSpeler1.getSpelerId() == startSpelerId) {
            echteStartSpeler = geladenSpeler1;
        } else if (geladenSpeler2.getSpelerId() == startSpelerId) {
            echteStartSpeler = geladenSpeler2;
        } else {
            return false;
        }

        Speler echteHuidigeSpeler;
        if (geladenSpeler1.getSpelerId() == huidigeSpelerId) {
            echteHuidigeSpeler = geladenSpeler1;
        } else if (geladenSpeler2.getSpelerId() == huidigeSpelerId) {
            echteHuidigeSpeler = geladenSpeler2;
        } else {
            return false;
        }

        this.huidigSpel.setSpeler1(this.speler1);
        this.huidigSpel.setSpeler2(this.speler2);
        this.huidigSpel.setStartSpeler(echteStartSpeler);
        this.huidigSpel.setHuidigeSpeler(echteHuidigeSpeler);
        this.huidigSpel.startSpel();

        int laatsteWorp = spelDAO.getLaatsteWorp(spelId);
        this.dobbelsteenworp = new Dobbelsteenworp();
        this.dobbelsteenworp.setWillekeurigeGetal(laatsteWorp);

        this.worpBeschikbaar = false;
        this.heeftGedobbeldDezeBeurt = false;

        this.resterendeTimerSeconden = spelDAO.getResterendeTimerSeconden(spelId);
        this.timerActief = isTimerModus() && !isTimerVerlopen();

        this.scoreSpeler1 = 0;
        this.scoreSpeler2 = 0;
        this.laatsteBeurtTijdSpeler1 = 0;
        this.laatsteBeurtTijdSpeler2 = 0;

        initialiseerKoning();
        laadPionnenUitState(pionStates);

        String[] speler1Info = spelerSpelInfoDAO.findBySpelIdEnSpelerId(spelId, this.speler1.getSpelerId());
        String[] speler2Info = spelerSpelInfoDAO.findBySpelIdEnSpelerId(spelId, this.speler2.getSpelerId());

        if (speler1Info != null) {
            this.scoreSpeler1 = Integer.parseInt(speler1Info[1]);
            this.laatsteBeurtTijdSpeler1 = Integer.parseInt(speler1Info[2]);
        }

        if (speler2Info != null) {
            this.scoreSpeler2 = Integer.parseInt(speler2Info[1]);
            this.laatsteBeurtTijdSpeler2 = Integer.parseInt(speler2Info[2]);
        }

        this.geselecteerdePion = null;
        resetGeselecteerdDoelvak();
        this.huidigeBeurt = null;

        resetDobbelStatusVoorNieuweBeurt();
        startNieuweBeurt();
        hervatGespeeldeTijd();

        return true;
    }

    private void laadPionnenUitState(List<Object[]> pionStates) {
        koningEigenaar = null;

        for (Object[] state : pionStates) {
            Integer spelerId = (Integer) state[0];
            String pionType = (String) state[2];
            String looprichting = (String) state[3];
            Integer bordRij = (Integer) state[5];
            Integer bordKolom = (Integer) state[6];
            Integer positieOpPad = (Integer) state[7];
            boolean isActief = (Boolean) state[8];
            boolean isUitSpel = (Boolean) state[9];
            boolean bestuurtKoning = (Boolean) state[10];
            boolean isVerslagen = (Boolean) state[11];

            if (PionType.KONING.name().equals(pionType)) {
                koning.setPionType(PionType.KONING);
                koning.setStatus(true);
                koning.setUitSpel(false);
                koning.setPositie(-1);
                koning.setRij(bordRij == null ? 1 : bordRij);
                koning.setKolom(bordKolom == null ? getAantalKolommen() / 2 : bordKolom);

                if (spelerId == null) {
                    koningEigenaar = null;
                } else if (spelerId == speler1.getSpelerId()) {
                    koningEigenaar = speler1;
                } else if (spelerId == speler2.getSpelerId()) {
                    koningEigenaar = speler2;
                } else {
                    koningEigenaar = null;
                }

                continue;
            }

            Pion pion = new Pion();
            pion.setEigenaar(spelerId != null && spelerId == speler1.getSpelerId() ? speler1 : speler2);
            pion.setPionType(PionType.valueOf(pionType));

            if (isActief) {
                pion.setStatus(true);
            } else {
                pion.deactiveerPion();
            }
            if(isVerslagen){
                pion.verslaagPion();
            }

            pion.setUitSpel(isUitSpel);

            if (looprichting != null && !looprichting.isEmpty()) {
                pion.setLooprichting(looprichting.charAt(0));
            }

            pion.setPositie(positieOpPad == null ? -1 : positieOpPad);
            pion.setRij(bordRij == null ? -1 : bordRij);
            pion.setKolom(bordKolom == null ? -1 : bordKolom);

            if (pion.getEigenaar() == speler1) {
                speler1.voegPionToe(pion);
            } else {
                speler2.voegPionToe(pion);
            }
        }
    }
    /**
     * Slaat het huidige spel op met status {@code GEPAUZEERD}.
     *
     * <p>Deze methode wordt gebruikt wanneer een speler het spel tijdelijk wil onderbreken.
     * Ze stopt eerst de huidige beurt, werkt datum en tijd bij, en bewaart daarna de
     * spelstatus in de databank zodat het spel later verder gespeeld kan worden.
     *
     * <p>Als er geen databankverbinding is, het spel niet geldig is, of het spel al
     * afgelopen is, gebeurt er niets.
     */
    public void slaHuidigSpelOpEnPauzeer() {
        if (!isDatabankBeschikbaar()) {
            return;
        }

        if (huidigSpel == null || huidigSpel.getSpelId() <= 0) {
            return;
        }

        if (!huidigSpel.isGestart()) {
            return;
        }

        if (huidigSpel.getGewonnenSpeler() != null) {
            return;
        }

        stopEnBewaarHuidigeBeurt();
        huidigSpel.setDatum(java.time.LocalDate.now());
        huidigSpel.setSpelTijd(java.time.LocalTime.now());

        slaHuidigeSpelStatusOp("GEPAUZEERD");
    }

    private void slaHuidigeBeurtOp() {
        if (huidigSpel == null || huidigSpel.getSpelId() <= 0) {
            return;
        }

        if (huidigeBeurt == null || huidigeBeurt.getHuidigeSpeler() == null) {
            return;
        }

        BeurtDAO beurtDAO = new BeurtDAO();
        beurtDAO.create(
                huidigSpel.getSpelId(),
                huidigeBeurt.getHuidigeSpeler().getSpelerId(),
                huidigeBeurt.getDuurInSeconden(),
                beurtScore
        );
    }

    private int getAantalStartPionnen() {
        return switch (bordGrootte) {
            case KLEIN -> 5;
            case NORMAAL -> 9;
            case GROOT -> 15;
        };
    }

    private int[][] getStartVakkenVoorSpeler(Speler speler) {
        int kolommen = getAantalKolommen();
        int aantalPionnen = getAantalStartPionnen();
        int[][] startVakken = new int[aantalPionnen][2];

        if (speler == speler1) {
            for (int i = 0; i < aantalPionnen; i++) {
                startVakken[i][0] = 0;
                startVakken[i][1] = i;
            }
        } else {
            for (int i = 0; i < aantalPionnen; i++) {
                startVakken[i][0] = 2;
                startVakken[i][1] = kolommen - 1 - i;
            }
        }

        return startVakken;
    }

    // koning logica
    public String getKoningAfbeeldingPad() {
        if (koningEigenaar == null) {
            return "/pionnen/wit-koning.png";
        }

        if (koningEigenaar == speler1) {
            return "/pionnen/man-koning.png";
        }

        return "/pionnen/vrouw-koning.png";
    }

    private boolean isGeldigeKoningZet() {
        if (koning == null || huidigSpel == null || huidigSpel.getHuidigeSpeler() == null) {
            return false;
        }

        if (koningEigenaar != huidigSpel.getHuidigeSpeler()) {
            return false;
        }

        if (!isVakBinnenBord(geselecteerdDoelRij, geselecteerdDoelKolom)) {
            return false;
        }

        int worp = getLaatsteWorp();
        if (worp <= 0) {
            return false;
        }

        int verschilRij = Math.abs(koning.getRij() - geselecteerdDoelRij);
        int verschilKolom = Math.abs(koning.getKolom() - geselecteerdDoelKolom);

        int afstand = verschilRij + verschilKolom;

        if (afstand < 1 || afstand > worp) {
            return false;
        }

        Pion pionOpDoelvak = getPionOpVak(geselecteerdDoelRij, geselecteerdDoelKolom, koning);

        if (pionOpDoelvak != null && pionOpDoelvak.getEigenaar() == huidigSpel.getHuidigeSpeler()) {
            return false;
        }

        return true;
    }

    private boolean isVakBinnenBord(int rij, int kolom) {
        return rij >= 0 && rij < 3 && kolom >= 0 && kolom < getAantalKolommen();
    }

    private void voerKoningZetUit() {
        Pion pionOpDoelvak = getPionOpVak(geselecteerdDoelRij, geselecteerdDoelKolom, koning);

        if (pionOpDoelvak != null && pionOpDoelvak.getEigenaar() != huidigSpel.getHuidigeSpeler()) {
            verwijderPionVanBord(pionOpDoelvak);
            verhoogScoreVoorPion(koningAlsPseudopion(), 20);
        } else {
            verhoogScoreVoorPion(koningAlsPseudopion(), 10);
        }

        koning.setRij(geselecteerdDoelRij);
        koning.setKolom(geselecteerdDoelKolom);
    }

    private Pion koningAlsPseudopion() {
        Pion pseudo = new Pion();
        pseudo.setEigenaar(huidigSpel.getHuidigeSpeler());
        return pseudo;
    }

    //Britt: tellen van gestarte pionnen (ook gebruikt om view de juiste kleur aan vakken te laten geven)
    public int getAantalGestartePionnen(Speler speler)
    {
        int aantalGestartePionnen =0;
        for (Pion pion : speler.getPionnen()) {
            if (pion.isStatus() && !pion.isUitSpel()) {
                aantalGestartePionnen++;
            }
            if(pion.getVerslagen()){
                aantalGestartePionnen++;
            }
        }

        return aantalGestartePionnen;
    }

    //Britt: tellen van gestarte pionnen apart getrokken zodat deze ook elders kan aangeroepen worden
    // reserveer pionnen start plaats
    public int[] getVolgendStartVak(Speler speler) {

        int aantalGestartePionnen = getAantalGestartePionnen(speler);
        if (aantalGestartePionnen > getAantalStartPionnen()) {
            return null;
        }

        if (speler == speler1) {
            return new int[]{0, aantalGestartePionnen};
        } else {
            return new int[]{2, getAantalKolommen() - 1 - aantalGestartePionnen};
        }
    }
}
