module com.example.mytunes {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.media;
    requires jaudiotagger;


    opens com.example.mytunes to javafx.fxml;
    exports com.example.mytunes;
}