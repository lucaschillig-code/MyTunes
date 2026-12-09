package com.example.mytunes;

import javafx.scene.image.ImageView;

import java.io.Serializable;

//Denne klasse beskriver en sang med titel, kunstner, tid og mp3-fil. Den er Serializable, så sangene kan gemmes til fil.
public class Sang implements Serializable {
    private static final long serialVersionUID = 1L;

    private String sangTitel;
    private String sangKunstner;
    private int sangTid;
    private String mp3fil;

    //transient betyder, at billedet ikke bliver gemt, når sangen gemmes til fil
    private transient ImageView billede;

    //Opretter en ny sang med de fire oplysninger
    public Sang(String sangTitel, String sangKunstner, int sangTid, String mp3fil) {
        this.sangTitel = sangTitel;
        this.sangKunstner = sangKunstner;
        this.sangTid = sangTid;
        this.mp3fil = mp3fil;
    }

    //Ændrer navnet på mp3-filen
    public void setMp3fil(String mp3fil) {
        this.mp3fil = mp3fil;
    }

    //Returnerer navnet på mp3-filen
    public String getMp3fil() {
        return mp3fil;
    }

    //Ændrer sangens titel
    public void setSangTitel(String sangTitel) {
        this.sangTitel = sangTitel;
    }

    //Returnerer sangens titel
    public String getSangTitel() {
        return sangTitel;
    }

    //Ændrer sangens kunstner
    public void setSangKunstner(String sangKunstner) {
        this.sangKunstner = sangKunstner;
    }

    //Returnerer sangens kunstner
    public String getSangKunstner() {
        return sangKunstner;
    }

    //Ændrer sangens længde i sekunder
    public void setSangTid(int sangTid) {
        this.sangTid = sangTid;
    }

    //Returnerer sangens længde i sekunder
    public int getSangTid() {
        return sangTid;
    }
}