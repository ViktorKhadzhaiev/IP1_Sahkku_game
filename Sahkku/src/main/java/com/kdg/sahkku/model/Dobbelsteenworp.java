package com.kdg.sahkku.model;

import java.util.Random;

public class Dobbelsteenworp {
    private int dobbelsteenworp;
    private Random willekeurigGetal;

    public Dobbelsteenworp(){
        willekeurigGetal = new Random();
    }
    public int werp(){
        dobbelsteenworp = willekeurigGetal.nextInt(4);
        return dobbelsteenworp;
    }
    public int getWorp(){
        return dobbelsteenworp;
    }
}
