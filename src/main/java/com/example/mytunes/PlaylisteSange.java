package com.example.mytunes;

import java.io.Serializable;

//Klassen gemmer informationen som bliver vist i PlaylistSangeTableview, da der kun er 1 kolonne bliver alt gemt under sangInfoPlayliste
public class PlaylisteSange implements Serializable {
    private static final long serialVersionUID = 1L;

    private String sangInfoPlayliste;
    private Sang sang;

    //Konstruktøren som også beslutter hvordan hver række sang i en playliste skal opsættes
    public PlaylisteSange(Sang sang) {
        this.sang = sang;
        this.sangInfoPlayliste = sang.getSangTitel() + " - " + sang.getSangKunstner();
    }

    public void setSangInfoPlayliste(String sangInfoPlayliste) {
        this.sangInfoPlayliste = sangInfoPlayliste;
    }

    public String getSangInfoPlayliste() {
        return sangInfoPlayliste;
    }

    //Giver adgang til at modtage en specifik sang som er gemt i en playliste.
    public Sang getSang() {
        return sang;
    }
}