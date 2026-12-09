package com.example.mytunes;

import javafx.scene.control.*;

import javafx.scene.layout.VBox;

import java.util.Optional;

//Denne klasser håndtere alle metoder som skal udføres med Sang klassen
public class PlaylisteManage extends DialogVindue{

    private MyTunesController myTunesController;
    private Playliste playliste;
    private TextField titelfelt = new TextField();

    //Konstruktør indeholder controlleren til nem referering af metoder og observable lister
public PlaylisteManage(MyTunesController myTunesController, Playliste playliste) {
    this.myTunesController = myTunesController;
    this.playliste = playliste;
}

    //Tilføjer en playliste til playlistes observable liste
    public void tilføjPlayliste() {
        Dialog<ButtonType> dialogvindue = new Dialog<>();
        dialogvindue.setTitle("Tilføj Playliste");
        dialogvindue.setHeaderText("Ny playliste");
        dialogvindue.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        titelfelt.setPromptText("Playliste navn:");

        dialogvindue.getDialogPane().setContent(new VBox(10, titelfelt));
        Optional<ButtonType> knap = dialogvindue.showAndWait();

        if (knap.isPresent() && knap.get() == ButtonType.OK) {
            try {
                Playliste ny = new Playliste(titelfelt.getText(), playliste.getAntalSange(), playliste.getSamlagtTid());
                myTunesController.getPlaylister().add(ny);
                myTunesController.opdaterTabeller();
            } catch (NumberFormatException e) {
                System.out.println("tid skal være et helt tal");
            }
        }
    }

    //bliver ikke brugt, men var en idé
    @Override
    void gem() {

    }

    //Redigere en playlists navn ved at ændre titelfelt og kalde setPlaylistnavn fra Playliste
    public void redigerPlayliste(Playliste p) {
        Dialog<ButtonType> dialogvindue = new Dialog();
        dialogvindue.setTitle("Rediger Playliste");
        dialogvindue.setHeaderText("Playliste");
        dialogvindue.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        VBox box = new VBox(titelfelt);
        dialogvindue.getDialogPane().setContent(box);

        titelfelt.setText(p.getPlaylisteNavn());

        Optional<ButtonType> knap = dialogvindue.showAndWait();

        if (knap.isPresent() && knap.get() == ButtonType.OK) {
            p.setPlaylisteNavn(titelfelt.getText());
            myTunesController.opdaterTabeller();
        }


    }
}
