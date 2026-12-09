package com.example.mytunes;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

//Denne klasse styrer begyndelsen af programmet
public class MyTunesMain extends Application {
    private FXMLLoader fxmlLoader;

    @Override
    public void start(Stage stage) throws IOException {
        fxmlLoader = new FXMLLoader(MyTunesMain.class.getResource("mytunes-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("MyTunes");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }

    //Stop starter så snart programmet bliver lukket og kalder en metode i Logger som gemmer alt data som er serializable
    @Override
    public void stop() throws IOException {
        MyTunesController c = fxmlLoader.getController();
        Logger l = new Logger(c);
        l.gem();

    }
}
