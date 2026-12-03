package com.example.mytunes;

import javafx.scene.image.ImageView;

import java.io.Serializable;

public class Sang implements Serializable {
    private static final long serialVersionUID = 1L;

    private String sangTitel;
    private String sangKunstner;
    private int sangTid;
    private String mp3fil;
    private String sangBilledeFilNavn;

    private transient ImageView billede;

    public Sang(String sangTitel, String sangKunstner, int sangTid, String mp3fil, String sangBilledeFilNavn) {
        this.sangTitel = sangTitel;
        this.sangKunstner = sangKunstner;
        this.sangTid = sangTid;
        this.mp3fil = mp3fil;
        this.sangBilledeFilNavn = sangBilledeFilNavn;
    }



    public void setMp3fil(String mp3fil) {
        this.mp3fil = mp3fil;
    }

    public String getMp3fil() {
        return mp3fil;
    }

    public void setSangTitel(String sangTitel) {
        this.sangTitel = sangTitel;
    }

    public String getSangTitel() {
        return sangTitel;
    }

    public void setSangKunstner(String sangKunstner) {
        this.sangKunstner = sangKunstner;
    }

    public String getSangKunstner() {
        return sangKunstner;
    }

    public void setSangTid(int sangTid) {
        this.sangTid = sangTid;
    }

    public int getSangTid() {
        return sangTid;
    }

    public String getSangBillede(){return sangBilledeFilNavn;}
}
