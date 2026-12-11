package com.example.mytunes;

import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.text.Text;
import java.io.*;
import java.util.Collections;
import java.util.Optional;

public class MyTunesController {

    @FXML
    private Button forrigeKnapID;

    @FXML
    private TableColumn<Sang, String> kunstnerKolonne;

    @FXML
    private Button nyPlaylisteID;

    @FXML
    private Button nySangID;

    @FXML
    private Button næsteKnapID;

    @FXML
    private TableView<PlaylisteSange> playlistSangeTableview;

    @FXML
    private TableColumn<Playliste, Integer> playlisteAntalSangeKolonne;

    @FXML
    private TableColumn<Playliste, String> playlisteNavnKolonne;

    @FXML
    private TableColumn<PlaylisteSange, String> playlisteSangeKolonne;

    @FXML
    public TableView<Playliste> playlisteTableview;

    @FXML
    private TableColumn<Playliste, String> playlisteTidKolonne;

    @FXML
    private Text playlisterTitel;

    @FXML
    private Button redigerPlaylisteID;

    @FXML
    private Button redigerSangID;

    @FXML
    private ImageView sangBillede;

    @FXML
    private TableColumn<Sang, String> sangKolonne;

    @FXML
    private TableColumn<Sang, String> sangTidKolonne;

    @FXML
    public TableView<Sang> sangeTableview;

    @FXML
    private Text tidText;

    @FXML
    private Text sangeTitel;

    @FXML
    private Button sletPlaylisteID;

    @FXML
    private Button sletSangID;

    @FXML
    private Button sletSangPlaylistID;

    @FXML
    private Button startKnapID;

    @FXML
    private TextField søgSangTekstfelt;

    @FXML
    private Text søgSangTitel;

    @FXML
    private Slider tidSlider;

    @FXML
    private Text valgtePlaylistTitel;

    @FXML
    private Slider volumeSlider;

    @FXML
    private Text sangNavnText;

    @FXML
    private Text kunstnerNavnText;

    private PlaylisteSange afspilletPs;
    private ContextMenu menu = new ContextMenu();
    private final ObservableList<Sang> sangObsListe = FXCollections.observableArrayList();
    private final ObservableList<Playliste> playlisteObsListe = FXCollections.observableArrayList();
    private MenuItem miSpilSang = new MenuItem("Afspil");
    private Menu miTilføjTilPlayliste = new Menu("Tilføj til playliste");
    private MenuItem miRedigerSang = new MenuItem("Rediger sang");
    private MenuItem miSletSang = new MenuItem("Slet sang");
    private Playliste playliste = new Playliste("", 0, 0);
    private Sang afspilletSang;
    private MediaPlayer mediaPlayer;

    public void initialize() {

        playlistSangeTableview.setVisible(false);
        volumeSlider.setValue(50);
        volumeSlider.valueProperty().addListener((obs, gammel, ny) -> {
            if (mediaPlayer != null) mediaPlayer.setVolume(ny.doubleValue() / 100);
        });

        sangKolonne.setCellValueFactory(new PropertyValueFactory<Sang, String>("sangTitel"));
        kunstnerKolonne.setCellValueFactory(new PropertyValueFactory<Sang, String>("sangKunstner"));
        sangTidKolonne.setCellValueFactory(data -> new SimpleStringProperty(formaterTid(data.getValue().getSangTid())));

        playlisteNavnKolonne.setCellValueFactory(new PropertyValueFactory<Playliste, String>("playlisteNavn"));
        playlisteAntalSangeKolonne.setCellValueFactory(new PropertyValueFactory<Playliste, Integer>("antalSange"));

        playlisteTidKolonne.setCellValueFactory(data -> new SimpleStringProperty(formaterTid(data.getValue().getSamlagtTid())));
        playlisteSangeKolonne.setCellValueFactory(new PropertyValueFactory<PlaylisteSange, String>("sangInfoPlayliste"));

        playlisteTableview.setItems(playlisteObsListe);
        sangeTableview.setItems(sangObsListe);
        søgSangTekstfelt.textProperty().addListener((obs) -> {
            søgSang();
        });

        playlisteTableview.getSelectionModel().selectedItemProperty().addListener((obs, gammel, valgt) -> {
            if (valgt != null) {
                playlistSangeTableview.setVisible(true);
                playlistSangeTableview.setItems(valgt.getSange());
                valgtePlaylistTitel.setText(valgt.getPlaylisteNavn());
            }
        });

        MenuItem miOp = new MenuItem("Flyt op");
        MenuItem miNed = new MenuItem("Flyt ned");
        MenuItem miStart = new MenuItem("Afspil");
        miOp.setOnAction(e -> flytOp());
        miNed.setOnAction(e -> flytNed());
        miStart.setOnAction(e -> startPauseKnap(e));
        playlistSangeTableview.setContextMenu(new ContextMenu(miStart, miOp, miNed));
        if (mediaPlayer != null){
            tidSlider.valueProperty().addListener(new InvalidationListener() {
                public void invalidated(Observable ov) {
                    if (tidSlider.isValueChanging()) {
                        // Ganger varighed med procenter beregnet af slider positionen
                        mediaPlayer.seek(mediaPlayer.getTotalDuration().multiply(tidSlider.getValue() / 100.0));
                    }
                }
            });
        }

        sangeTableview.getSelectionModel().selectedItemProperty().addListener((obs, gammel, ny) -> {
            if (ny != null) playlistSangeTableview.getSelectionModel().clearSelection();
        });

        playlistSangeTableview.getSelectionModel().selectedItemProperty().addListener((obs, gammel, ny) -> {
            if (ny != null) sangeTableview.getSelectionModel().clearSelection();
        });

        // Vi bruger setCellFactory her i stedet for setCellValueFactory, fordi det er her, vi bestemmer, hvordan cellen vises (nummer foran teksten).
        playlisteSangeKolonne.setCellFactory(col -> new TableCell<PlaylisteSange, String>() {
            protected void updateItem(String tekst, boolean tom) {
                super.updateItem(tekst, tom);
                if (tom || tekst == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText((getIndex() + 1) + ". " + tekst);
                }
            }
        });

        try {
            læsData();
        } catch (Exception e) {
            System.out.println("Kunne ikke læse: " + e.getMessage());
        }
    }

    @FXML
    // Næste knap tager det objekt man har valgt også vælger den næste i rækken (og det gør den igennem tableviewet)
    void næsteKnap(ActionEvent event) {
        int i = nuværendeIndex();
        if (i >= 0 && i < playlistSangeTableview.getItems().size() - 1) {
            playlistSangeTableview.getSelectionModel().select(i + 1);
            afspilletSang = null;
            startPauseKnap(event);
        }
    }

    //en variabel som skal være true hvis noget skal slettes.
    private boolean bekræft(String besked) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, besked, ButtonType.YES, ButtonType.NO);
        alert.setHeaderText(null);

        Optional<ButtonType> svar = alert.showAndWait();

        if (svar.isPresent() && svar.get() == ButtonType.YES) {
            return true;
        }
        return false;
    }

    @FXML
    // Forrige knap tager det objekt man har valgt også vælger den forrige i rækken (og det gør den igennem tableviewet)
    void forrigeKnap(ActionEvent event) {
        int i = nuværendeIndex();
        if (i > 0) {
            playlistSangeTableview.getSelectionModel().select(i - 1);
            afspilletSang = null;
            startPauseKnap(event);
        }
    }

    //den kalder logger klassen og køre læs metoden
    public void læsData() throws IOException, ClassNotFoundException {
        new Logger(this).læs();
    }

    /*
    returnerer nummeret på den række i playlisten, der spiller lige nu. Spiller der ikke noget derfra
    returnerer den nummeret på den række, du har markeret.
    */
    private int nuværendeIndex() {
        if (afspilletPs != null) {
            return playlistSangeTableview.getItems().indexOf(afspilletPs);
        }
        return playlistSangeTableview.getSelectionModel().getSelectedIndex();
    }

    @FXML
    void nyPlayliste(ActionEvent event) {
        new PlaylisteManage(this, playliste).tilføjPlayliste();
    }

    @FXML
    void nySang(ActionEvent event) {
        new SangManage(this).tilføjSang();;
    }

    @FXML
    void redigerPlayliste(ActionEvent event) {
        Playliste p = playlisteTableview.getSelectionModel().getSelectedItem();
        if (p != null) {
            redigerLinjePlayliste(p);
            valgtePlaylistTitel.setText(p.getPlaylisteNavn());
        }
    }

    @FXML
    void redigerSang(ActionEvent event) {
        Sang s = sangeTableview.getSelectionModel().getSelectedItem();
        if (s != null)
            redigerLinjeSang(s);
    }

    @FXML
    void sletPlayliste(ActionEvent event) {
        Playliste valgt = playlisteTableview.getSelectionModel().getSelectedItem();
        if (valgt != null && bekræft("Vil du slette playlisten?")) {
            playlisteObsListe.remove(valgt);
            playlisteTableview.getSelectionModel().clearSelection();
            playlistSangeTableview.setItems(FXCollections.observableArrayList());
            valgtePlaylistTitel.setText("");
            playlistSangeTableview.setVisible(false);
        }
    }

    @FXML
    void sletSang(ActionEvent event) {
        Sang valgt = sangeTableview.getSelectionModel().getSelectedItem();
        if (valgt != null && bekræft("Vil du slette sangen?")) {
            sangObsListe.remove(valgt);
            if (valgt.equals(afspilletSang) && mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING)
                mediaPlayer.pause();
        }
    }

    @FXML
    void sletSangPlaylist(ActionEvent event) {
        PlaylisteSange valgt = playlistSangeTableview.getSelectionModel().getSelectedItem();
        Playliste p = playlisteTableview.getSelectionModel().getSelectedItem();
        if (valgt != null && p != null && bekræft("Vil du fjerne sangen fra playlisten?")) {
            p.getSange().remove(valgt);
            p.setTid(valgt.getSang().getSangTid());
            p.antalSangeMinus();
            p.tidMinus();
            if (mediaPlayer != null && mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING)
                mediaPlayer.pause();
            playlisteTableview.refresh();
        }
    }

    @FXML
    /*
    Tjekker hvilket tableview sangen ligger i og starter passende handling
    vores start/pause knap som først tjekker om der er en sang der bliver afspillet lige nu
    hvis der ikke er så afspiller den en sang ellers så pauser den sangen
     */
    void startPauseKnap(ActionEvent event) {
        Sang s = null;
        PlaylisteSange ps = playlistSangeTableview.getSelectionModel().getSelectedItem();
        if (ps != null) s = ps.getSang();
        if (s == null) s = sangeTableview.getSelectionModel().getSelectedItem();
        if (s == null) return;

        try {
            if (s != afspilletSang) {
                if (mediaPlayer != null) mediaPlayer.stop();
                mediaPlayer = new MediaPlayer(new Media(String.valueOf(getClass().getResource("MP3/" + s.getMp3fil()))));
                mediaPlayer.setVolume(volumeSlider.getValue() / 100);
                tilføjTidListener();
                mediaPlayer.setOnEndOfMedia(() -> {
                    startKnapID.setText("▶");
                    if (afspilletPs != null) {
                        næsteKnap(null);
                    } else if (sangeTableview.getSelectionModel().getSelectedIndex() < sangeTableview.getItems().size() - 1) {
                        sangeTableview.getSelectionModel().selectNext();
                        afspilletSang = null;
                        startPauseKnap(null);
                    }
                });
                afspilletSang = s;
                afspilletPs = ps;
                visSangInfo(s);
            }
            if (mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
                mediaPlayer.pause();
                startKnapID.setText("▶");


            } else {
                mediaPlayer.play();
                startKnapID.setText("⏸");

            }
        } catch (Exception e) {
            System.out.println("Fejl: " + e.getMessage());
        }
    }

    @FXML
    // laver en context menu der åbner med afspil sang, tilføj til playliste, rediger sang, slet sang.
    void sangHøjreKlik(MouseEvent mouseEvent) {

        if (mouseEvent.getButton() == MouseButton.SECONDARY /*&& højreKlikCheck*/) {
            if (sangeTableview.getSelectionModel().getSelectedItem() != null) {
                Sang s = sangeTableview.getSelectionModel().getSelectedItem();
                miSpilSang.setOnAction(event -> {
                    Media lyd = new Media(String.valueOf(getClass().getResource("MP3/" + s.getMp3fil())));
                    mediaPlayer = new MediaPlayer(lyd);
                    mediaPlayer.setVolume(volumeSlider.getValue() / 100);
                    tilføjTidListener();
                    mediaPlayer.seek(mediaPlayer.getStartTime());
                    mediaPlayer.play();
                    afspilletSang = s;
                    visSangInfo(s);
                    startKnapID.setText("⏸");
                    menu.hide();
                });
                miTilføjTilPlayliste.getItems().clear();
                //en sekundær menu viser playlisterne som sangen kan tilføjes til.
                for (Playliste p : playlisteObsListe) {
                    MenuItem item = new MenuItem(p.getPlaylisteNavn());
                    item.setOnAction(event -> {
                        p.setTid(s.getSangTid());
                        p.tilføjSang(s);
                        p.antalSangePlus();
                        p.TidPlus();
                        playlisteTableview.refresh();
                    });
                    miTilføjTilPlayliste.getItems().add(item);
                }
                miRedigerSang.setOnAction(event -> redigerLinjeSang(s));
                miSletSang.setOnAction(event -> sletSang(event));

                menu.getItems().clear();
                menu.getItems().addAll(miSpilSang, miTilføjTilPlayliste,miRedigerSang,miSletSang);
                menu.show(sangeTableview, mouseEvent.getScreenX(), mouseEvent.getScreenY());
            }
        }
        if(mouseEvent.getButton() == MouseButton.PRIMARY)
        {
            menu.hide();
        }
    }
    // håndtere søgning efter en sang
    private void søgSang()
    {
        String søgning = søgSangTekstfelt.getText();
        ObservableList<Sang> resultat = FXCollections.observableArrayList();
        // går igennem alle sange i observable listen og putter dem i en ny observable liste som bliver vist i samme tabelvindue
        for (Sang s : sangObsListe){
            if(s.getSangTitel().toLowerCase().contains(søgning) || s.getSangKunstner().toLowerCase().contains(søgning))
            {
                resultat.add(s);
            }
        }
        //viser den originale observable liste ved tomt søgefelt
        if (søgning.isEmpty())
        {
            sangeTableview.setItems(sangObsListe);
        } else {
            sangeTableview.setItems(resultat);
        }
    }
    //det er en listener som bruges til tidslider og tid text når sangens afspilningstid ændre sig
    private void tilføjTidListener() {
        mediaPlayer.currentTimeProperty().addListener((obs, gammel, ny) -> {
            //opdatere kun når man ikke trækker i slideren
            if (!tidSlider.isValueChanging()) {
                tidSlider.setValue(ny.toSeconds() /
                        mediaPlayer.getTotalDuration().toSeconds() * 100);
            }

            tidText.setText(formaterTid((int) ny.toSeconds()));
        });
    }
    private void visSangInfo(Sang s) {
        sangNavnText.setText(s.getSangTitel());
        kunstnerNavnText.setText(s.getSangKunstner());
    }

    private void redigerLinjeSang (Sang s){
        new SangManage(this).redigerSang(s);
    }

    private void redigerLinjePlayliste (Playliste p){
        new PlaylisteManage(this, p).redigerPlayliste(p);
    }

    //metoder som kaldes når man højreklikker på en sang i en playliste
    //finder sangen i listen og bytter plads med sang minus 1 i tabelviewet
    void flytOp() {
        int i = playlistSangeTableview.getSelectionModel().getSelectedIndex();
        if (i > 0) {
            Collections.swap(playlistSangeTableview.getItems(), i, i - 1);
            //rykker selected med den rykkede sang
            playlistSangeTableview.getSelectionModel().select(i - 1);
        }
    }
    //gør det samme bare omvendt
    void flytNed() {
        int i = playlistSangeTableview.getSelectionModel().getSelectedIndex();
        if (i >= 0 && i < playlistSangeTableview.getItems().size() - 1) {
            Collections.swap(playlistSangeTableview.getItems(), i, i + 1);
            playlistSangeTableview.getSelectionModel().select(i + 1);
        }
    }

    public void tilføjSangTilListe(Sang s) {
        sangObsListe.add(s);
    }

    public ObservableList<Playliste> getPlaylister() {
        return playlisteObsListe;
    }

    public ObservableList<Sang> getSange() {
        return sangObsListe;
    }

    public void opdaterTabeller() {
        playlisteTableview.refresh();
        sangeTableview.refresh();
    }
    // viser timer : minutter : sekunder
    public String formaterTid(int sek) {
        return sek/60/60 + ":" + String.format("%02d", (sek / 60) % 60) + ":" + String.format("%02d", sek % 60);
    }
}