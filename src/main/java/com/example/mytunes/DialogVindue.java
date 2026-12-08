package com.example.mytunes;
import javafx.scene.control.*;


public abstract class DialogVindue {

    protected Dialog<ButtonType> dialog;


    public void dialogvindue() {
        Dialog<ButtonType> dialogvindue = new Dialog<>();
        dialogvindue.setTitle("Tilføj sang");
        dialogvindue.setHeaderText("Ny sang");
        dialogvindue.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

    }
    abstract void gem();

    public void fotryd() {

    }
}
