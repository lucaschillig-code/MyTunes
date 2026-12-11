package com.example.mytunes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;

//Denne klasse beskriver en playliste med et navn, en samlet tid og en liste af sange. Den er Serializable, så playlisterne kan gemmes til fil.
public class Playliste implements Serializable {
    private static final long serialVersionUID = 1L;

    private String playlisteNavn;
    private int samlagtTid = 0;
    private int tid;

    //gemteSange er den almindelige liste, som bliver gemt til fil
    private ArrayList<PlaylisteSange> gemteSange = new ArrayList<>();
    //sange bruges i programmet og vises i tabellen. Den er transient, fordi en ObservableList ikke kan gemmes til fil
    private transient ObservableList<PlaylisteSange> sange = FXCollections.observableArrayList();
    private int antalSange = 0;


    //Opretter en ny playliste med navn, antal sange og tid
    public Playliste(String playlisteNavn, int antalSange, int tid) {
        this.playlisteNavn = playlisteNavn;
        this.antalSange = antalSange;
        this.samlagtTid = tid;
    }

    //Returnerer hvor mange sange der er i playlisten lige nu
    public int getAntalSange() {
        return sange.size();
    }

    //Ændrer længden på den sidst tilføjede sang
    public void setTid(int tid) {
        this.tid = tid;
    }

    //Bliver kaldt automatisk, når playlisten læses fra fil. Den opretter en ny tom sange-liste, da den ikke blev gemt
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

    //Returnerer den samlede tid for alle sange i playlisten
    public int getSamlagtTid() {
        return samlagtTid;
    }

    public void setSamlagtTid(int samlagtTid) {
        this.samlagtTid = samlagtTid;
    }

    //Returnerer playlistens navn
    public String getPlaylisteNavn() {
        return playlisteNavn;
    }

    //Ændrer playlistens navn
    public void setPlaylisteNavn(String playlisteNavn) {
        this.playlisteNavn = playlisteNavn;
    }

    //Returnerer listen med sange i playlisten
    public ObservableList<PlaylisteSange> getSange() {
        return sange;
    }

    //Kopierer sangene over i den liste, der kan gemmes, før der gemmes til fil
    public void forGem() {
        gemteSange = new ArrayList<>(sange);
    }

    //Kopierer sangene tilbage i den liste, der bruges i programmet, efter der er læst fra fil
    public void efterLæs() {
        sange = FXCollections.observableArrayList(gemteSange);
    }

    //Tilføjer en sang til playlisten
    public void tilføjSang(Sang s) {
        sange.add(new PlaylisteSange(s));
    }

    //Tæller antal sange én op og returnerer det nye tal
    public int antalSangePlus() {
        antalSange++;
        return antalSange;
    }

    public int antalSangeMinus() {
        antalSange--;
        return antalSange;
    }

    //Lægger sidste sangs tid til den samlede tid og returnerer den nye samlede tid
    public int TidPlus() {
        samlagtTid += tid;
        return samlagtTid;
    }

    public int tidMinus() {
        samlagtTid -= samlagtTid;
        return samlagtTid;
    }

    //Gør at playlistens navn vises, når den bruges i fx en ComboBox
    @Override
    public String toString() {
        return playlisteNavn;
    }
}