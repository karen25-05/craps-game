package com.example.crapsgame80.controllers;

import com.example.crapsgame80.models.AlertBox;
import com.example.crapsgame80.models.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;


/**
 * This class control the Game GUI
 * @author Jhonathan Delgado
 * @version 1.0
 */
public class GameController {

    private Player player;
    @FXML
    private ImageView imgViewDado1;

    @FXML
    private ImageView imgViewDado2;

    @FXML
    Label nicknameLabel;

    @FXML
    private Button playButton;

    /**
     * Represent the information area
     * @serial
     */
    @FXML
    private TextArea informationTextArea;

    /**
     * This method is a event handler for play button
     * @param event ActionEvent: represent the event
     * @see #showAlert
     */
    @FXML
    void onActionPlayButton(ActionEvent event) {
        // String information = informationTextArea.getText();
        // showAlert(information);
        int num=(int) (Math.random() * 6 )+1;
        int num2=(int) (Math.random() * 6 )+1;
       // com/example/crapsgame80/images/dices/dice1.png

        String dado1 = "/com/example/crapsgame80/images/dices/dice" + num + ".png";
        String dado2= "/com/example/crapsgame80/images/dices/dice"+num2+".png";
        System.out.println(dado1);


        System.out.println(dado2);

        imgViewDado1.setImage(new Image(getClass().getResourceAsStream(dado1)));
        imgViewDado2.setImage(new Image(getClass().getResourceAsStream(dado2)));
        // (Opcional) Muestra la suma en el área de texto
        int suma = num + num2;
        informationTextArea.setText("Sacaste: " + num + " y " + num2 + " → Total: " + suma);

    }
    /**
     * Show AlerBox
     * @param information
     * @since 1.0
     */
    public void showAlert(String information) {
        AlertBox alertBox = new AlertBox();
        alertBox.showInformationAlert(
                "FPOE Gr.80",
                "Saludo",
                information
        );
    }

    @FXML
    void onKeyPressedInformationTextArea(KeyEvent event) {
        System.out.println(event.getCode());
        System.out.println(event.getSource());
        System.out.println(event.getTarget());
        System.out.println(event.getEventType());
        System.out.println(event.getCharacter());
    }

    public void setPlayer(Player player) {
        this.player = player;
        this.nicknameLabel.setText(player.getNickname());
    }



}
