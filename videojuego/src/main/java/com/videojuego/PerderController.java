package com.videojuego;

import javafx.fxml.FXML;

public class PerderController {
    
    @FXML 
    public void continuarJuego(){
        Juego.getInstancia().reiniciarJuegoCompleto();
    }
    @FXML
    public void salirJuego(){
     System.exit(0);
    }
}
