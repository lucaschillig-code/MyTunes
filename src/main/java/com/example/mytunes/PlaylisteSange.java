package com.example.mytunes;

import java.io.Serializable;

public class PlaylisteSange implements Serializable {
    private static final long serialVersionUID = 1L;


    private String sangInfoPlayliste;

    public PlaylisteSange(String sangInfoPlayliste) {
        this.sangInfoPlayliste = sangInfoPlayliste;
    }

    public void setSangInfoPlayliste(String sangInfoPlayliste) {
        this.sangInfoPlayliste = sangInfoPlayliste;
    }

    public String getSangInfoPlayliste() {
        return sangInfoPlayliste;
    }
}
