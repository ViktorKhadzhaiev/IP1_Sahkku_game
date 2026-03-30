package com.kdg.sahkku.model;

import java.util.Random;

public class Dobbelsteenworp {
    private int dobbelsteenworp;
    private Random random;
    private int willekeurigeGetal;

    public Dobbelsteenworp(){
        this.random = new Random();
        this.willekeurigeGetal = 0;
    }

    public void rolDobbelstenen() {
        this.willekeurigeGetal = random.nextInt(4)+1;
    }

    public int getWillekeurigeGetal() {
        return willekeurigeGetal;
    }
}
