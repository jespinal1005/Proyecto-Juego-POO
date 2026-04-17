package com.videojuego;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TableColumn;

public class RankingController implements Initializable{
   @FXML private Button btnRegistrar;
   @FXML private TextField txtNombre;
   @FXML private TextField txtNombreUsuario;
   @FXML private TableView <Player>tbJugador;
   public ObservableList<Player>players;
   private int puntuacionFinal;
   

   public RankingController(){
   players=FXCollections.observableArrayList();
   //players.add(new Player("Carlos Enriquez", "jumpy2343", 4500));
  // players.add(new Player("Marcos Florez", "doe2312", 15000));
  // players.add(new Player("Maria Flores", "player0", 20000));
   }

   public void cargarAlumnos(){
    try{
      players.clear();
    BufferedReader br= new BufferedReader(new FileReader("Players.csv"));
    String line;
    while((line=br.readLine())!=null){
      if(line.trim().isEmpty()) continue;
      String partes[]=line.split(",");

      players.add(new Player(partes[0],partes[1],Integer.parseInt(partes[2])));
    }

    }catch(Exception e){
      e.printStackTrace();
    }

   }
   
   public void setPuntuacionFinal(int puntuacion){
      this.puntuacionFinal=puntuacion;
   }

   public void guardarAlumnosCSV(Player player){
      try{
      BufferedWriter br= new BufferedWriter(new FileWriter("Players.csv",true));
      br.write(player.toCSV());
      br.newLine();
      br.close();
      }catch(Exception e){
         e.printStackTrace();
      }
   }

   public void actualizarAlumnosCSV(){
      try{
      BufferedWriter bw= new BufferedWriter(new FileWriter("Players.csv"));
      for (Player player: players){
         bw.write(player.toCSV());
         bw.newLine();
      }
        bw.close();
      }catch(Exception e){
         e.printStackTrace();
      }
   }

   @FXML
   public void jugarDeNuevo() throws IOException{
      Juego.puntuacion=0;
      Juego.setRoot("Menu");
   }
   @FXML
   public void salir() throws IOException{
      System.exit(0);
   }
   @FXML 
   private void agregarRegistro(){
    String error=comprobarRegistro();
    if(!error.isEmpty()){
      Alert alert= new Alert(Alert.AlertType.WARNING);
      alert.setTitle("Error");
      alert.setHeaderText("No has ingresado lo siguiente a los espacios: ");
      alert.setContentText(error);
      alert.showAndWait();
      return;
    }else{
     Player newPlayer=new Player(txtNombre.getText(),txtNombreUsuario.getText(),this.puntuacionFinal);
         players.add(newPlayer);
         players.sort((a,b)-> Integer.compare(b.getPuntuacion(),a.getPuntuacion()));
         if(players.size()>10){
            players.remove(10);
         }
         actualizarAlumnosCSV();
    }
  

   }

   public boolean comprobacionRanking(int actPunt){
      cargarAlumnos();
      if(players.size()<10){
         return true;
      }
    int menorPuntuacion=players.get(0).getPuntuacion();
    for(Player p: players){
      if(p.getPuntuacion()<menorPuntuacion){
         menorPuntuacion=p.getPuntuacion();
      }
    }
return actPunt>menorPuntuacion;
   }
  
   
   private String comprobarRegistro(){
     String errores="";
     if(txtNombre.getText().isEmpty()){
       errores+="No se ha ingresado el nombre\n";
     }if(txtNombreUsuario.getText().isEmpty()){
      errores+="No se ha Ingresado el nombre de usuario\n";
     }

     Pattern patternNombre= Pattern.compile("[a-zA-Z ]+");
     Matcher matcherNombre=patternNombre.matcher(txtNombre.getText());
     if(!matcherNombre.matches()){
       errores+="El nombre no es totalmente valido\n";
   }
  
     Pattern patternUserName=Pattern.compile("[a-zA-Z0-9 ]+");
     Matcher matcherUserName=patternUserName.matcher(txtNombreUsuario.getText());
     if(!matcherUserName.matches()){
      errores+="El userName no tiene caracteristicas validad\n";
     }
     return errores;

   }

   @FXML 
   public void actualizarRegistro(){
      Player nuevoPlayer= tbJugador.getSelectionModel().getSelectedItem();
      nuevoPlayer.setNombreJugador(txtNombre.getText());
      nuevoPlayer.setUsuarioJugador(txtNombreUsuario.getText());
      actualizarAlumnosCSV();

   }

   @Override
   public void initialize(URL arg0, ResourceBundle arg1) {
      cargarAlumnos();
     tbJugador.setItems(players);
     
     TableColumn<Player, String>colNombre= new TableColumn<Player,String>("Nombre");
     colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreJugador"));
     tbJugador.getColumns().add(colNombre);

     TableColumn<Player,String>colUser=new TableColumn<Player,String>("Nombre Usuario");
     colUser.setCellValueFactory(new PropertyValueFactory<>("usuarioJugador"));
     tbJugador.getColumns().add(colUser);

     TableColumn<Player,String>colPuntuacion=new TableColumn<Player,String>("Puntuaciones");
     colPuntuacion.setCellValueFactory(new PropertyValueFactory<>("puntuacion"));
     tbJugador.getColumns().add(colPuntuacion);


   }

}