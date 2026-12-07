package com.example.mytunes;

import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.AudioFileIO;
import org.jaudiotagger.audio.AudioHeader;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.audio.exceptions.ReadOnlyFileException;
import org.jaudiotagger.tag.TagException;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

public class SangManage extends Dialogvindue {

    private MyTunesController myTunesController;

    private ComboBox<Playliste> playlisteComboBox;
    private ComboBox<String> genreComboBox = new ComboBox<>();
    private TextField titelfelt = new TextField();
    private TextField tidsfelt = new TextField();
    private TextField mp3felt = new TextField();
    private TextField kunstnerfelt = new TextField();
    private TextField billedefelt = new TextField();
    private File billedeValg;

    public SangManage(MyTunesController myTunesController) {
        this.myTunesController = myTunesController;
    }

    public void tilføjSang() {
        Dialog<ButtonType> dialogvindue = new Dialog<>();
        dialogvindue.setTitle("Tilføj sang");
        dialogvindue.setHeaderText("Ny sang");
        dialogvindue.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        playlisteComboBox = new ComboBox<>(myTunesController.getPlaylister());
        genreComboBox.getItems().addAll("POP", "Rock", "Country", "techno");
        genreComboBox.setPromptText("Vælg genre");
        mp3felt.setEditable(false);
        mp3felt.setPromptText("vælg MP3");
       kunstnerfelt.setPromptText("Kunstner:");
        titelfelt.setPromptText("Titel:");
        playlisteComboBox.setPromptText("Vælg playliste");
        tidsfelt.setEditable(false);

        Button mp3knap = new Button("Vælg fil");
        mp3knap.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.setInitialDirectory(new File("src/main/resources/com/example/mytunes/MP3"));
            FileChooser.ExtensionFilter lydFilter = new FileChooser.ExtensionFilter("lydFilter", "*.mp3", "*.wav");
            fc.getExtensionFilters().add(lydFilter);
            File valgt = fc.showOpenDialog(mp3knap.getScene().getWindow());
            if (valgt != null) {
                try {
                    AudioFile lydfil = AudioFileIO.read(valgt);
                    AudioHeader header = lydfil.getAudioHeader();

                    int varighed = header.getTrackLength();

                    tidsfelt.setText(String.valueOf(varighed));
                    mp3felt.setText(valgt.getName());

                } catch (CannotReadException | IOException | TagException | ReadOnlyFileException |
                         InvalidAudioFrameException a)
                {

                }
                mp3felt.setText(valgt.getName());
            }
        });

        dialogvindue.getDialogPane().setContent(new VBox(10, titelfelt, kunstnerfelt, tidsfelt, genreComboBox, playlisteComboBox, new HBox(5, mp3felt, mp3knap)));
        Optional<ButtonType> knap = dialogvindue.showAndWait();

        if (knap.isPresent() && knap.get() == ButtonType.OK) {
            try {

                int tid = Integer.parseInt(tidsfelt.getText());
                Sang ny = new Sang(titelfelt.getText(), kunstnerfelt.getText(), tid, mp3felt.getText(),billedefelt.getText());
                myTunesController.tilføjSangTilListe(ny);

                Playliste valgtPlayliste = playlisteComboBox.getValue();
                if (valgtPlayliste != null) {
                    valgtPlayliste.setTid(tid);
                    valgtPlayliste.tilføjSang(ny);
                    valgtPlayliste.antalSangePlus();
                    valgtPlayliste.TidPlus();
                    myTunesController.opdaterTabeller();
                }

            } catch (NumberFormatException e) {
                System.out.println("tid skal være et helt tal");
            }
        }
    }

    public TextField getTitelfelt() {
        return titelfelt;
    }

    public TextField getKunstnerfelt() {
        return kunstnerfelt;
    }

    public TextField getTidsfelt() {
        return tidsfelt;
    }

    public TextField getMp3felt() {
        return mp3felt;
    }

    @Override
    void gem() {

    }

    public void redigerSang(Sang s) {

        Dialog<ButtonType> dialogvindue = new Dialog<>();
        dialogvindue.setTitle("Rediger sang");
        dialogvindue.setHeaderText("Sang");
        dialogvindue.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        titelfelt.setText(s.getSangTitel());
        kunstnerfelt.setText(s.getSangKunstner());
        tidsfelt.setText(String.valueOf(s.getSangTid()));
        mp3felt.setText(s.getMp3fil());
        mp3felt.setEditable(false);
        mp3felt.setText(s.getMp3fil());
        mp3felt.setEditable(false);
        FileChooser billedefilechooser = new FileChooser();
        Button b = new Button("Vælg billede");
        b.setOnAction(event1 -> {
            billedefilechooser.setInitialDirectory(new File("src/main/resources/com/example/tableviewelev"));
            billedeValg = billedefilechooser.showOpenDialog(b.getScene().getWindow());
        });
        Button mp3knap = new Button("Vælg fil");
        mp3knap.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.setInitialDirectory(new File("src/main/resources/com/example/mytunes/MP3"));
            FileChooser.ExtensionFilter lydFilter = new FileChooser.ExtensionFilter("lydFilter", "*.mp3", "*.wav");
            fc.getExtensionFilters().add(lydFilter);
            File valgt = fc.showOpenDialog(dialogvindue.getDialogPane().getScene().getWindow());
            if (valgt != null) {
                mp3felt.setText(valgt.getName());
            }
        });

        VBox box = new VBox(10, titelfelt, kunstnerfelt, tidsfelt, new HBox(5, mp3felt, mp3knap),new HBox(5, mp3felt, mp3knap));
        dialogvindue.getDialogPane().setContent(box);

        Optional<ButtonType> knap = dialogvindue.showAndWait();

        if (knap.isPresent() && knap.get() == ButtonType.OK) {
            try {
                s.setSangTitel(titelfelt.getText());
                s.setSangKunstner(kunstnerfelt.getText());
                s.setSangTid(Integer.parseInt(tidsfelt.getText()));
                s.setMp3fil(mp3felt.getText());
                myTunesController.sangeTableview.refresh();
                myTunesController.sangeTableview.sort();
            } catch (NumberFormatException e) {
                System.out.println("tid skal være et helt tal");
            }
        }
    }
}