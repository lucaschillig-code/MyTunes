package com.example.mytunes;

import java.io.Serializable;

public class PlaylisteSange implements Serializable {
    private static final long serialVersionUID = 1L;

    private String sangInfoPlayliste;
    private Sang sang;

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

    public Sang getSang() {
        return sang;
    }
}