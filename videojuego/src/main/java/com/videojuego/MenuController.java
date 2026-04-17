package com.videojuego;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MenuController {
    @FXML public Button iniciarJuego;
    @FXML public Button btnKirby;
    @FXML public Button btnPikachu;
    @FXML public Button btnSonic;
    
    private void switchToSecondary() throws IOException {
       Juego app= new Juego();
    }
    @FXML
    public void initialize(){
        iniciarJuego.setDisable(true);
    }
    @FXML
    private void inicioJuego(){
        if(Juego.getInstancia()!=null){
        Juego.getInstancia().comenzarJuego();
        }
    }
    
    @FXML
    private void comoJugarView() throws IOException{
      Juego.setRoot("ComoJugar");
    }
    
    
    @FXML 
    private void inicioKirby(){
      ejecutarSeleccion(0,btnKirby);
    }

    @FXML 
    public void inicioPikachu(){
      ejecutarSeleccion(1,btnPikachu);
    }

    @FXML
    public void inicioSonic(){
    ejecutarSeleccion(2,btnSonic);
    
    }

    private void ejecutarSeleccion(int id, Button botonSeleccionado){
        Juego jg= Juego.getInstancia();
        if(jg!=null){
            jg.seleccionarPersonaje(id);
            iniciarJuego.setDisable(false);
            estadoBotones(botonSeleccionado);
        }
    }
    private void estadoBotones(Button botonSeleccionado){
        btnKirby.setDisable(false);
        btnPikachu.setDisable(false);
        btnSonic.setDisable(false);
        botonSeleccionado.setDisable(true);
    }

}
