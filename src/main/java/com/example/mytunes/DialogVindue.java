package com.example.mytunes;
import javafx.scene.control.*;

/*
Denne klasse bliver ikke brugt, idéen var at lave en abstract class som håndtere selve oprettelsen af dialogvinduer,
men eftersom at hver dialogvindue indholdte vidt forskellige data besluttede vi os i slutningen af droppe denne idé.
 */
public abstract class DialogVindue {

    protected Dialog<ButtonType> dialog;

    public void dialogvindue() {
        Dialog<ButtonType> dialogvindue = new Dialog<>();
        dialogvindue.setTitle("Tilføj sang");
        dialogvindue.setHeaderText("Ny sang");
        dialogvindue.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

    }
    abstract void gem();

}
