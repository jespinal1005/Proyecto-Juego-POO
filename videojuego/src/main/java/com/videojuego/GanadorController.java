package com.videojuego;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

public class GanadorController {
    

    @FXML
    public void continuarRanking() throws IOException{
       RankingController rc= new RankingController();
       if(rc.comprobacionRanking(Juego.puntuacion)){
        FXMLLoader loader= new FXMLLoader(getClass().getResource("Ranking.fxml"));
        Parent rootRanking =loader.load();
        RankingController controller=loader.getController();
        controller.setPuntuacionFinal(Juego.puntuacion);
        Juego.getInstancia().getScene().setRoot(rootRanking);
       }else{
        Juego.puntuacion=0;
        Juego.getInstancia().setRoot("Menu");
       }
    }
}
