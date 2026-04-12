package com.kdg.sahkku.model;

import com.kdg.sahkku.dao.*;

import java.util.ArrayList;
import java.util.List;

public class SahkkuModel {
    private Speler speler1;
    private Speler speler2;
    private Grootte bordGrootte;
    private Modus modus;
    private Moeilijkheidsgraad moeilijkheidsgraad;
    private Spel huidigSpel;
    private Dobbelsteenworp dobbelsteenworp;
    private boolean databankBeschikbaar;
    private boolean worpBeschikbaar;
    private boolean heeftGedobbeldDezeBeurt;
    private int geselecteerdDoelRij = -1;
    private int geselecteerdDoelKolom = -1;
    private Pion geselecteerdePion;
    private Pion koning;
    private Beurt huidigeBeurt;
    private int laatsteBeurtTijdSpeler1;
    private int laatsteBeurtTijdSpeler2;
    private int scoreSpeler1;
    private int scoreSpeler2;
    private static final int DEFAULT_TIMER_SECONDS = 300; // 5 min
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

    public void startNieuwSpel(Speler speler1,
                               Speler speler2,
                               Speler startSpeler,
                               Grootte bordGrootte,
                               Modus modus,
                               Moeilijkheidsgraad moeilijkheidsgraad) {

        this.speler1 = speler1;
        this.speler2 = speler2;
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
        resetGeselecteerdDoelvak();

        initialiseerPionnen();
        initialiseerKoning();

        resetDobbelStatusVoorNieuweBeurt();
        resetModusTimer();

        this.huidigSpel.setHuidigeSpeler(startSpeler);
        startNieuweBeurt();
    }

    public Spel getHuidigSpel(){return this.huidigSpel;}

    public boolean isDatabankBeschikbaar() {
        return databankBeschikbaar;
    }

    public void setDatabankBeschikbaar(boolean databankBeschikbaar) {
        this.databankBeschikbaar = databankBeschikbaar;
    }

    public void initialiseerPionnen() {
        this.speler1.getPionnen().clear();
        this.speler2.getPionnen().clear();

        maakStartPionnenVoorSpeler(speler1);
        maakStartPionnenVoorSpeler(speler2);
    }

    private void maakStartPionnenVoorSpeler(Speler speler) {
        for (int i = 0; i < 5; i++) {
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

    public void setSpeler1(Speler speler1) {
        this.speler1 = speler1;
    }

    public void setSpeler2(Speler speler2) {
        this.speler2 = speler2;
    }

    public Grootte getBordGrootte() {
        return bordGrootte;
    }

    public void setBordGrootte(Grootte bordGrootte) {
        this.bordGrootte = bordGrootte;
    }

    public Modus getModus() {
        return modus;
    }

    public Moeilijkheidsgraad getMoeilijkheidsgraad() {
        return moeilijkheidsgraad;
    }


    public void setHuidigSpel(Spel huidigSpel) {
        this.huidigSpel = huidigSpel;
    }

    public Dobbelsteenworp getDobbelsteenworp() {
        return dobbelsteenworp;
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

        if (!pion.isStatus()) {
            return;
        }

        if (pion.getRij() == koning.getRij() && pion.getKolom() == koning.getKolom()) {
            verwijderKoningClaimVanAllePionnen();
            pion.claimKoning();
        }
    }

    private void verwijderKoningClaimVanAllePionnen() {
        for (Pion pion : speler1.getPionnen()) {
            pion.verliesKoning();
        }

        for (Pion pion : speler2.getPionnen()) {
            pion.verliesKoning();
        }
    }

    public Pion getPionMetKoningClaim() {
        for (Pion pion : speler1.getPionnen()) {
            if (pion.isBestuurtKoning()) {
                return pion;
            }
        }

        for (Pion pion : speler2.getPionnen()) {
            if (pion.isBestuurtKoning()) {
                return pion;
            }
        }

        return null;
    }

    public Speler getSpelerMetKoningClaim() {
        Pion pion = getPionMetKoningClaim();
        if (pion == null) {
            return null;
        }
        return pion.getEigenaar();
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

    private boolean isWinnendePion(Pion pion) {
        if (pion == null) {
            return false;
        }

        if (!pion.isStatus()) {
            return false;
        }

        if (!pion.isBestuurtKoning()) {
            return false;
        }

        int[][] pad = getPadVoorPion(pion);
        return pion.getPositie() == pad.length - 1;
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

        int[][] pad = getPadVoorPion(geselecteerdePion);

        boolean juistStartVak = geselecteerdDoelRij == pad[0][0]
                && geselecteerdDoelKolom == pad[0][1];

        if (!juistStartVak) {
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

        if (geselecteerdDoelRij != verwachteRij || geselecteerdDoelKolom != verwachteKolom) {
            return false;
        }

        return true;
    }

    public boolean voerGeselecteerdeZetUit() {
        if (!isGeldigeZet()) {
            return false;
        }

        if (!geselecteerdePion.isStatus()) {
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
        int startPositie = getStartPositieVoorGeselecteerdePion();

        if (startPositie == -1) {
            return;
        }

        verhoogScoreVoorPion(geselecteerdePion, 10);

        geselecteerdePion.activeerPion();
        geselecteerdePion.setPositie(startPositie);
        updatePionVakOpBasisVanPositie(geselecteerdePion);
        updateLooprichtingOpBasisVanPad(geselecteerdePion);
    }

    private void voerVerplaatsZetUit() {
        int[][] pad = getPadVoorPion(geselecteerdePion);
        int doelPositie = berekenDoelPositieMetOverslaan(geselecteerdePion, getLaatsteWorp());

        if (doelPositie == -1) {
            return;
        }

        int doelRij = pad[doelPositie][0];
        int doelKolom = pad[doelPositie][1];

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

    private int getStartPositieVoorGeselecteerdePion() {
        if (geselecteerdePion == null) {
            return -1;
        }
        return 0;
    }

    private int[][] getPadVoorPion(Pion pion) {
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

    private boolean isVakBezetDoorEigenPion(int rij, int kolom, Pion huidigePion) {
        Pion pionOpVak = getPionOpVak(rij, kolom, huidigePion);

        if (pionOpVak == null) {
            return false;
        }

        return pionOpVak.getEigenaar() == huidigePion.getEigenaar();
    }

    private void verwijderPionVanBord(Pion pion) {
        if (pion == null) {
            return;
        }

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
        if (huidigSpel == null || huidigSpel.getHuidigeSpeler() == null) {
            return;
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
        int[][] pad = new int[(kolommen * 6) - 3][2];
        int index = 0;

        // heen
        for (int kolom = 0; kolom < kolommen; kolom++) {
            pad[index][0] = 0;
            pad[index][1] = kolom;
            index++;
        }

        for (int kolom = kolommen - 1; kolom >= 0; kolom--) {
            pad[index][0] = 1;
            pad[index][1] = kolom;
            index++;
        }

        for (int kolom = 0; kolom < kolommen; kolom++) {
            pad[index][0] = 2;
            pad[index][1] = kolom;
            index++;
        }

        // terug (zonder laatste vak dubbel toe te voegen)
        for (int kolom = kolommen - 2; kolom >= 0; kolom--) {
            pad[index][0] = 2;
            pad[index][1] = kolom;
            index++;
        }

        for (int kolom = 1; kolom < kolommen; kolom++) {
            pad[index][0] = 1;
            pad[index][1] = kolom;
            index++;
        }

        for (int kolom = kolommen - 2; kolom >= 0; kolom--) {
            pad[index][0] = 0;
            pad[index][1] = kolom;
            index++;
        }

        return pad;
    }

    private int[][] maakPadVoorSpeler2() {
        int kolommen = getAantalKolommen();
        int[][] pad = new int[(kolommen * 6) - 3][2];
        int index = 0;

        // heen
        for (int kolom = 0; kolom < kolommen; kolom++) {
            pad[index][0] = 2;
            pad[index][1] = kolom;
            index++;
        }

        for (int kolom = kolommen - 1; kolom >= 0; kolom--) {
            pad[index][0] = 1;
            pad[index][1] = kolom;
            index++;
        }

        for (int kolom = 0; kolom < kolommen; kolom++) {
            pad[index][0] = 0;
            pad[index][1] = kolom;
            index++;
        }

        // terug
        for (int kolom = kolommen - 2; kolom >= 0; kolom--) {
            pad[index][0] = 0;
            pad[index][1] = kolom;
            index++;
        }

        for (int kolom = 1; kolom < kolommen; kolom++) {
            pad[index][0] = 1;
            pad[index][1] = kolom;
            index++;
        }

        for (int kolom = kolommen - 2; kolom >= 0; kolom--) {
            pad[index][0] = 2;
            pad[index][1] = kolom;
            index++;
        }

        return pad;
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

    public boolean isSpeler1AanZet() {
        return huidigSpel != null
                && huidigSpel.isGestart()
                && huidigSpel.getHuidigeSpeler() != null
                && speler1 != null
                && huidigSpel.getHuidigeSpeler().getSpelerId() == speler1.getSpelerId();
    }

    public boolean isSpeler2AanZet() {
        return huidigSpel != null
                && huidigSpel.isGestart()
                && huidigSpel.getHuidigeSpeler() != null
                && speler2 != null
                && huidigSpel.getHuidigeSpeler().getSpelerId() == speler2.getSpelerId();
    }

    public boolean isSpeler2Computer() {
        return speler2 != null && speler2.getSpelerType() == SpelerType.COMPUTER;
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
        return statistiekDAO.getStatistiekTekstenVoorSpelerEnModus(spelerNaam, "VEROVERING");
    }

    public String[] getStatistiekKingsQuestTeksten(String spelerNaam) {
        StatistiekDAO statistiekDAO = new StatistiekDAO();
        return statistiekDAO.getStatistiekTekstenVoorSpelerEnModus(spelerNaam, "KINGS_QUEST");
    }

    public String[] getStatistiekTimeRunTeksten(String spelerNaam) {
        StatistiekDAO statistiekDAO = new StatistiekDAO();
        return statistiekDAO.getStatistiekTekstenVoorSpelerEnModus(spelerNaam, "TIME_RUN");
    }

    // tegen computer AI speler
    public boolean voerEersteGeldigeComputerZetUit() {
        if (huidigSpel == null || huidigSpel.getHuidigeSpeler() == null) {
            return false;
        }

        Speler huidigeSpeler = huidigSpel.getHuidigeSpeler();

        for (Pion pion : huidigeSpeler.getPionnen()) {
            if (!pion.isStatus() && getLaatsteWorp() != 1) {
                continue;
            }

            for (int rij = 0; rij < 3; rij++) {
                for (int kolom = 0; kolom < getAantalKolommen(); kolom++) {
                    if (isComputerZetGeldig(pion, rij, kolom)) {
                        geselecteerdePion = pion;
                        geselecteerdDoelRij = rij;
                        geselecteerdDoelKolom = kolom;

                        boolean uitgevoerd = voerGeselecteerdeZetUit();
                        resetSelectieNaZet();
                        return uitgevoerd;
                    }
                }
            }
        }

        return false;
    }

    private boolean isComputerZetGeldig(Pion pion, int rij, int kolom) {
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

    public boolean verwerkComputerBeurt() {
        if (huidigSpel == null || !huidigSpel.isGestart() || !isHuidigeSpelerComputer()) {
            return false;
        }

        if (heeftGedobbeldDezeBeurt()) {
            return false;
        }

        gooiDobbelsteen();

        // 1. als worp 1: probeer eerst een pion te activeren
        if (getLaatsteWorp() == 1) {
            Pion teActiveren = zoekEersteInactievePionVanHuidigeSpeler();
            if (teActiveren != null) {
                geselecteerdePion = teActiveren;
                int[][] pad = getPadVoorPion(teActiveren);
                geselecteerdDoelRij = pad[0][0];
                geselecteerdDoelKolom = pad[0][1];

                if (voerGeselecteerdeZetUit()) {
                    beurtAfrondenNaComputerZet();
                    return true;
                }
            }
        }

        // 2. anders: probeer eerste actieve pion die kan bewegen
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
                beurtAfrondenNaComputerZet();
                return true;
            }
        }

        // 3. geen zet mogelijk -> beurt overslaan
        huidigSpel.wisselVanSpeler();
        resetDobbelStatusVoorNieuweBeurt();
        startNieuweBeurt();
        resetSelectieNaZet();
        return true;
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


    public boolean voerKoningClaimZetUitAlsMogelijk() {
        if (huidigSpel == null || huidigSpel.getHuidigeSpeler() == null || koning == null) {
            return false;
        }

        Speler huidigeSpeler = huidigSpel.getHuidigeSpeler();

        for (Pion pion : huidigeSpeler.getPionnen()) {
            if (!pion.isStatus() && getLaatsteWorp() != 1) {
                continue;
            }

            if (isComputerZetGeldig(pion, koning.getRij(), koning.getKolom())) {
                geselecteerdePion = pion;
                geselecteerdDoelRij = koning.getRij();
                geselecteerdDoelKolom = koning.getKolom();

                boolean uitgevoerd = voerGeselecteerdeZetUit();
                resetSelectieNaZet();
                return uitgevoerd;
            }
        }

        return false;
    }

    public boolean voerSlaZetUitAlsMogelijk() {
        if (huidigSpel == null || huidigSpel.getHuidigeSpeler() == null) {
            return false;
        }

        Speler huidigeSpeler = huidigSpel.getHuidigeSpeler();

        for (Pion pion : huidigeSpeler.getPionnen()) {
            if (!pion.isStatus()) {
                continue; // slaan alleen met actieve pion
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

                boolean uitgevoerd = voerGeselecteerdeZetUit();
                resetSelectieNaZet();
                return uitgevoerd;
            }
        }

        return false;
    }

    public boolean voerActivatieZetUitAlsMogelijk() {
        if (huidigSpel == null || huidigSpel.getHuidigeSpeler() == null) {
            return false;
        }

        if (getLaatsteWorp() != 1) {
            return false;
        }

        Speler huidigeSpeler = huidigSpel.getHuidigeSpeler();

        for (Pion pion : huidigeSpeler.getPionnen()) {
            if (pion.isStatus()) {
                continue;
            }

            int[][] pad = getPadVoorPion(pion);
            int startRij = pad[0][0];
            int startKolom = pad[0][1];

            if (isComputerZetGeldig(pion, startRij, startKolom)) {
                geselecteerdePion = pion;
                geselecteerdDoelRij = startRij;
                geselecteerdDoelKolom = startKolom;

                boolean uitgevoerd = voerGeselecteerdeZetUit();
                resetSelectieNaZet();
                return uitgevoerd;
            }
        }

        return false;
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

    private int berekenDoelPositieMetOverslaan(Pion pion, int aantalStappen) {
        if (pion == null || aantalStappen <= 0) {
            return -1;
        }

        int[][] pad = getPadVoorPion(pion);
        int huidigePositie = pion.getPositie();

        if (huidigePositie < 0) {
            return -1;
        }

        int doelPositie = huidigePositie;

        for (int i = 0; i < aantalStappen; i++) {
            doelPositie++;

            if (doelPositie >= pad.length) {
                doelPositie = 0; // terug naar begin van pad
            }
        }

        while (isDoelvakBezetDoorEigenPion(pion, doelPositie)) {
            doelPositie++;

            if (doelPositie >= pad.length) {
                doelPositie = 0;
            }

            if (doelPositie == huidigePositie) {
                return -1;
            }
        }

        return doelPositie;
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


    // DB koppeling met de code
    private void slaSpelerSpelInfoOpBijNieuweGame() {
        if (huidigSpel == null || huidigSpel.getSpelId() <= 0) {
            return;
        }

        SpelerSpelInfoDAO spelerSpelInfoDAO = new SpelerSpelInfoDAO();

        spelerSpelInfoDAO.create(
                huidigSpel.getSpelId(),
                speler1.getSpelerId(),
                "ONBEKEND",
                0,
                0
        );

        spelerSpelInfoDAO.create(
                huidigSpel.getSpelId(),
                speler2.getSpelerId(),
                "ONBEKEND",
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

        if (speler1 == null || speler2 == null) {
            return;
        }

        if (speler1.getSpelerId() <= 0 || speler2.getSpelerId() <= 0) {
            return;
        }

        SpelPionDAO spelPionDAO = new SpelPionDAO();
        List<SpelPion> pionStates = new ArrayList<>();

        voegPionStatesToeVanSpeler(pionStates, speler1, "MANNEN");
        voegPionStatesToeVanSpeler(pionStates, speler2, "VROUWEN");

        spelPionDAO.vervangAllePionnenVanSpel(huidigSpel.getSpelId(), pionStates);
    }

    private void voegPionStatesToeVanSpeler(List<SpelPion> pionStates,
                                            Speler speler,
                                            String spelerGender) {
        for (int i = 0; i < speler.getPionnen().size(); i++) {
            Pion pion = speler.getPionnen().get(i);

            Integer bordRij = pion.isStatus() ? pion.getRij() : null;
            Integer bordKolom = pion.isStatus() ? pion.getKolom() : null;
            Integer positieOpPad = pion.getPositie() >= 0 ? pion.getPositie() : null;

            pionStates.add(new SpelPion(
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
                    pion.isBestuurtKoning()
            ));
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
                "MANNEN",
                scoreSpeler1,
                laatsteBeurtTijdSpeler1
        );

        dao.update(
                huidigSpel.getSpelId(),
                speler2.getSpelerId(),
                "VROUWEN",
                scoreSpeler2,
                laatsteBeurtTijdSpeler2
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

    public boolean laadOpgeslagenSpel(int spelId) {
        if (!isDatabankBeschikbaar()) {
            return false;
        }

        SpelDAO spelDAO = new SpelDAO();
        SpelerDAO spelerDAO = new SpelerDAO();
        SpelerSpelInfoDAO spelerSpelInfoDAO = new SpelerSpelInfoDAO();
        SpelPionDAO spelPionDAO = new SpelPionDAO();

        Spel opgeslagenSpel = spelDAO.findById(spelId);
        if (opgeslagenSpel == null) {
            return false;
        }

        int startSpelerId = spelDAO.getStartSpelerId(spelId);
        int huidigeSpelerId = spelDAO.getHuidigeSpelerId(spelId);

        if (startSpelerId <= 0 || huidigeSpelerId <= 0) {
            return false;
        }

        List<SpelPion> pionStates = spelPionDAO.findBySpelId(spelId);
        if (pionStates == null || pionStates.isEmpty()) {
            return false;
        }

        int speler1Id = spelerSpelInfoDAO.findSpelerIdBySpelIdEnGender(spelId, "MAN");
        int speler2Id = spelerSpelInfoDAO.findSpelerIdBySpelIdEnGender(spelId, "VROUW");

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

        this.worpBeschikbaar = laatsteWorp > 0;
        this.heeftGedobbeldDezeBeurt = laatsteWorp > 0;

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

        if (!this.heeftGedobbeldDezeBeurt) {
            startNieuweBeurt();
        }

        return true;
    }


    public List<String[]> getOnvoltooideSpellen() {
        SpelDAO spelDAO = new SpelDAO();
        return spelDAO.findPausedGames();
    }


    private void laadPionnenUitState(java.util.List<SpelPion> pionStates) {
        verwijderKoningClaimVanAllePionnen();

        for (SpelPion state : pionStates) {
            Pion pion = new Pion();
            pion.setEigenaar(state.getSpelerId() == speler1.getSpelerId() ? speler1 : speler2);
            pion.setPionType(PionType.valueOf(state.getPionType()));

            if (state.isActief()) {
                pion.setStatus(true);
            } else {
                pion.deactiveerPion();
            }

            pion.setUitSpel(state.isUitSpel());

            if (state.getLooprichtingPion() != null && !state.getLooprichtingPion().isEmpty()) {
                pion.setLooprichting(state.getLooprichtingPion().charAt(0));
            }

            pion.setPositie(state.getPositieOpPad() == null ? -1 : state.getPositieOpPad());
            pion.setRij(state.getBordRij() == null ? -1 : state.getBordRij());
            pion.setKolom(state.getBordKolom() == null ? -1 : state.getBordKolom());

            if (state.isBestuurtKoning()) {
                pion.claimKoning();
            }

            if (pion.getEigenaar() == speler1) {
                speler1.voegPionToe(pion);
            } else {
                speler2.voegPionToe(pion);
            }
        }
    }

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

}
