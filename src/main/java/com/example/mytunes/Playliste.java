package com.example.mytunes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class Playliste implements Serializable {
    private static final long serialVersionUID = 1L;

    private String playlisteNavn;
    private int samlagtTid = 0;
    private int tid;

    private ArrayList<PlaylisteSange> gemteSange = new ArrayList<>();
    private transient ObservableList<PlaylisteSange> sange = FXCollections.observableArrayList();
    private int antalSange = 0;


    public Playliste(String playlisteNavn, int antalSange, int tid) {
        this.playlisteNavn = playlisteNavn;
        this.antalSange = antalSange;
        this.samlagtTid = tid;
    }

    public int getAntalSange() {
        return sange.size();
    }

    public void setTid(int tid) {
        this.tid = tid;
    }

    private void readObject(ObjectInputStream ind) throws IOException, ClassNotFoundException {
        ind.defaultReadObject();
        sange = FXCollections.observableArrayList();
    }

    public int getTid() {
        return tid;
    }

    public void setAntalSange(int antalSange) {
        this.antalSange = antalSange;
    }

    public int getSamlagtTid() {
        return samlagtTid;
    }

    public void setSamlagtTid(int samlagtTid) {
        this.samlagtTid = samlagtTid;
    }

    public String getPlaylisteNavn() {
        return playlisteNavn;
    }

    public void setPlaylisteNavn(String playlisteNavn) {
        this.playlisteNavn = playlisteNavn;
    }

    public ObservableList<PlaylisteSange> getSange() {
        return sange;
    }

    public void forGem() {
        gemteSange = new ArrayList<>(sange);
    }

    public void efterLæs() {
        sange = FXCollections.observableArrayList(gemteSange);
    }

    public int antalSangePlus() {
        antalSange++;
        return antalSange;
    }

    public int TidPlus() {
        samlagtTid += tid;
        return samlagtTid;
    }

    public void tilføjSang(Sang nysang) {
        sange.add(new PlaylisteSange(nysang.getSangTitel() + " - " + nysang.getSangKunstner()));
    }

    @Override
    public String toString() {
        return playlisteNavn;
    }
}