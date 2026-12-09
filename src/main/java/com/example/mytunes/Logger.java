package com.example.mytunes;

import java.io.*;

/*
Denne klasse holder på metoderne som bliver kaldt når programmer stopper og starter, den gemmer alle variabler for klasserne,
og ved sang da der bruges observable list, bliver sangene gemt ned i en Arrayliste. Ved indlæsning sættes sangene ind i en observable liste igen.
 */
public class Logger {

    private MyTunesController myTunesController;
    private static final String playlisteOgSangFil = "PlaylisterOgSang.dat";


    public Logger(MyTunesController myTunesController) {

        this.myTunesController = myTunesController;
    }
    public void gem() throws IOException {
        for (Playliste p : myTunesController.getPlaylister()) p.forGem();
        ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(playlisteOgSangFil));
        outputStream.writeInt(myTunesController.getSange().size());
        for (Sang s : myTunesController.getSange()) outputStream.writeObject(s);
        outputStream.writeInt(myTunesController.getPlaylister().size());
        for (Playliste p : myTunesController.getPlaylister()) outputStream.writeObject(p);
        outputStream.close();
    }

    public void læs() throws IOException, ClassNotFoundException {
        File fil = new File(playlisteOgSangFil);
        if (!fil.exists()) return;
        ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(fil));
        int antalSange = objectInputStream.readInt();
        for (int i = 0; i < antalSange; i++) myTunesController.getSange().add((Sang) objectInputStream.readObject());
        int antalPlaylister = objectInputStream.readInt();
        for (int i = 0; i < antalPlaylister; i++) myTunesController.getPlaylister().add((Playliste) objectInputStream.readObject());
        objectInputStream.close();

        for (Playliste p : myTunesController.getPlaylister()) p.efterLæs();

    }

}
