package com.videojuego;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;



import com.videojuego.Clases.Enemigo;
import com.videojuego.Clases.Fondo;
import com.videojuego.Clases.Item;
import com.videojuego.Clases.Jugador;
import com.videojuego.Clases.JugadorAnimado;
import com.videojuego.Clases.Obstaculo;
import com.videojuego.Clases.Tile;
import com.videojuego.Clases.Animacion;
import com.videojuego.Clases.Arma;

/**
 * JavaFX App
 */
 public class Juego extends Application {
    private GraphicsContext graficos;
    private Group root;
    private Canvas lienzo;
    private static Scene scene;
    private int x=0;
    private int desplazamientoY=0;
    private int limiteSuperior=50;
    //private Jugador jugador;
    private JugadorAnimado jugadorAnimado;
    private Fondo fondo;
    public static boolean arriba;
    public static boolean abajo;
    public static boolean izquierda;
    public static boolean derecha;
    public static HashMap<String,Image> imagenes;
    private ArrayList<Enemigo> listaEnemigos;
    private ArrayList<Item> listaItems;
    private double tiempoUltimoGolpe=0;
    private double duracionProteccion=2.0;
    private long tiempoInicial;
    public static ArrayList<Arma> proyectiles= new ArrayList<>();
    private ArrayList<Obstaculo>listaObstaculos;
    private static Stage primaryStage;
    private static Juego instancia;
    private ArrayList<JugadorAnimado>personajes;
    private JugadorAnimado jugadorAct;
    private AnimationTimer animationTimer;
    public static int puntuacion=0;
    
   //Tile Maps
     private ArrayList<Tile> tiles;
    private int tilemap[][]={

             //Cierre 0-21
        {7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7},
        {7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7},
        {7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7},
        {7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7},
        {7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7},
        {7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7},
        {7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7},
        {7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7},
        {7,7,6,6,6,6,6,6,6,10,10,6,6,6,6,6,6,6,6,7,7,7,7},
        {7,7,6,6,6,6,6,6,6,10,10,6,6,6,6,6,6,6,6,7,7,7,7},
        {7,7,6,6,8,8,8,8,6,10,10,6,8,8,8,8,6,6,6,7,7,7,7},
        {7,7,6,6,8,8,8,8,6,10,10,6,8,8,8,8,6,6,6,7,7,7,7},
        {7,7,6,6,6,6,6,6,6,10,10,6,6,6,6,6,6,6,6,7,7,7,7},
        {7,7,6,6,8,8,8,8,6,10,10,6,8,8,8,8,6,6,6,7,7,7,7},
        {7,7,6,6,8,8,8,8,6,10,10,6,8,8,8,8,6,6,6,7,7,7,7},
        {7,7,6,6,6,6,6,6,6,10,10,6,6,6,6,6,6,6,6,7,7,7,7},     
        {7,7,6,6,8,8,8,8,6,10,10,6,8,8,8,8,6,6,6,7,7,7,7},
        {7,7,6,6,8,8,8,8,6,10,10,6,8,8,8,8,6,6,6,7,7,7,7},
        {7,7,6,6,6,6,6,6,6,10,10,6,6,6,6,6,6,6,6,7,7,7,7},
        {7,7,6,6,8,8,8,8,6,10,10,6,8,8,8,8,6,6,6,7,7,7,7},
        {7,7,6,6,8,8,8,8,6,10,10,6,8,8,8,8,6,6,6,7,7,7,7},
        {7,7,6,6,6,6,6,6,6,10,10,6,6,6,6,6,6,6,6,7,7,7,7},
        //Escena 6  22-62
        {4,4,4,4,4,4,4,4,4,10,10,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4},
        {4,4,4,4,4,4,4,4,4,10,10,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4},
        {4,4,4,4,4,4,4,4,4,10,10,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4},
        {4,4,4,4,4,4,4,4,4,10,10,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4},
        {4,4,4,4,4,4,4,4,4,10,10,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4},
        {4,4,4,4,4,4,4,4,4,10,10,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4},
        {4,4,4,4,4,4,4,4,4,10,10,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4},
        {4,4,4,4,4,4,4,4,4,10,10,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4},
        {4,4,4,4,4,4,4,4,4,10,10,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4},
        {7,7,11,11,11,11,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7},
        {7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7},
        {7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7},
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7,7}, 
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7,7},
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7,7},
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7,7},
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7,7},
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7,7},
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7,7},
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7,7},
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7,7},
        {7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7},
        {7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7},
        {7,7,7,7,7,7,7,7,7,7,7,7,7,10,10,10,10,7,7,7,7,7,7,7,7,7,7,7,7},
        {7,7,7,7,7,7,7,7,7,7,7,7,7,7,10,10,10,10,10,10,7,7,7,7,7,7,7,7},    
        {7,7,7,7,7,7,7,7,7,7,7,7,7,7,10,10,10,10,10,10,7,7,7,7,7,7,7,7},    
        {7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,10,10,10,10,10,10,10,10,7,7,7,7},
        {7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,10,10,10,10,10,10,7,7,7,7,7,7,7,},
        {7,7,7,7,7,7,7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7},      
        {7,7,7,7,7,7,7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7},
        {7,7,7,10,10,10,10,10,10,10,10,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7},
        {7,7,7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7},
        {7,7,7,7,7,7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7,7,7},
        {7,7,7,7,7,10,10,10,10,10,7,7,7,7,7,10,10,10,10,10,7,7,7,7,7,7,7},
        {7,10,7,7,7,7,7,10,10,10,10,7,7,7,7,7,7,7,10,10,10,10,7,7,7,7},
        {7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7,7,7,7},
        {7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7},
        {7,10,10,10,10,7,7,7,7,7,7,7,7,10,10,10,7,7,7,7,7,7,7,7,10,10,10,7,7},
        {7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7}, 
        {7,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,7,7,7,7},
        {7,7,7,7,7,7,7,7,7,10,10,10,7,7,7,7,7,7,7,7,7,7},    
        //escenario 5  63-102
        {7,7,7,7,7,7,7,7,7,6,6,6,7,7,7,7,7,7,7,7,7,7,7},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,5,5,5,5,5,5,5,5,5,5,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,5,5,5,5,5,5,5,5,5,5,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,5,5,5,5,5,5,5,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,5,5,5,5,5,5,5,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,5,5,5,5,5,5,5,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,5,5,5,5,5,5,5,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,5,5,5,5,5,5,5,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,5,5,5,5,5,5,5,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,5,5,5,5,5,5,5,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,2,10,10,10,2,2,2,2,2,2,2,10,10,10,2,2,2,2,2},
        {2,2,2,2,10,10,10,2,2,2,2,2,2,2,10,10,10,2,2,2,2,2},
        {2,2,2,2,10,10,10,2,2,2,2,2,2,2,10,10,10,2,2,2,2,2},
        {2,2,2,2,10,10,10,2,2,2,2,2,2,2,10,10,10,2,2,2,2,2},
        {2,2,2,2,10,10,10,2,2,2,2,2,2,2,10,10,10,2,2,2,2,2},
        {2,2,2,2,10,10,10,2,2,2,2,2,2,2,10,10,10,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,5,5,5,5,5,6,6,6,5,5,5,5,5,5,2,2,2,2,2,2},
        {2,2,2,2,2,2,2,2,2,10,10,10,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,2,2,2,10,10,10,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,6,6,6,6,6,6,6,6,6,6,6,6,6,5,2,2,2,2,2,2},
        {2,2,2,5,5,5,5,5,5,6,6,6,5,5,5,5,5,5,2,2,2,2,2,2},
        {2,2,2,2,2,2,2,2,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,2,2,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,2,2,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,2,5,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,2,5,6,6,6,5,5,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,2,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2,2},
        // Escenario 4  103-129
        {2,2,2,2,2,2,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2,2,2},
        {2,2,2,2,2,2,5,6,6,6,5,2,2,2,2,2,2,2,2,2,2,2,2,2},
        {3,3,10,10,10,6,5,5,6,6,5,5,2,3,3,3,3,3,3,3,3,3,3},
        {3,3,10,10,10,6,5,5,6,6,5,5,2,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,6,6,6,6,6,6,6,2,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,6,6,6,6,6,6,6,2,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,6,5,5,6,6,5,5,2,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,6,5,5,6,6,5,5,2,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,6,6,6,6,6,6,6,2,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,6,6,6,6,6,6,6,2,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,6,5,5,6,6,5,5,2,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,6,5,5,6,6,5,5,2,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,2,2,2,2,2,2,2,2,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,3,3,3,3,3,3,3,3,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,3,3,3,3,3,3,3,3,3,3,3,3,3,11,11,11,3,3},
        {3,3,10,10,10,3,3,3,3,3,3,3,3,3,3,3,3,3,10,10,10,3,3},
        {3,3,10,10,10,3,3,3,3,3,3,3,3,3,3,3,3,3,10,10,10,3,3},
        {3,3,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,3,3,3,3},
        {3,3,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,3,3,3,3},
        {3,3,3,3,3,3,3,3,3,10,10,10,3,3,3,3,3,3,3,3,3,3,3,3,3},
        {3,3,3,3,3,3,3,3,3,10,10,10,3,3,3,3,3,3,3,3,3,3,3,3,3},
        {3,3,3,3,3,3,3,3,3,10,10,10,3,3,3,3,3,3,3,3,3,3,3,3,3},      
        // Escenario 3 130-147
        {3,3,3,3,3,3,3,3,3,10,10,10,3,3,3,3,3,3,3,3,3,3,3,3,3},
        {7,7,5,5,5,5,5,5,9,10,10,10,9,5,5,5,5,5,5,7,7,7,7},
        {7,7,5,5,5,5,5,9,9,10,10,10,9,9,5,5,5,5,5,7,7,7,7},
        {7,7,5,5,5,5,9,9,9,10,10,10,9,9,9,5,5,5,5,7,7,7,7},    
        {7,7,5,5,5,11,11,11,11,11,11,11,11,11,11,11,5,5,5,7,7,7,7},
        {7,7,5,5,11,11,11,11,11,11,11,11,11,11,11,11,11,5,5,7,7,7,7}, 
        {7,7,5,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,5,7,7,7},
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7},
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7},
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7}, 
        {7,7,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,7,7,7},     
        {7,7,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,7,7,7}, //
        {7,7,5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,5,7,7,7},
        {7,7,5,5,9,9,9,9,9,9,9,9,9,9,9,9,9,5,5,7,7,7,7},     
        {7,7,5,5,5,9,9,9,9,9,9,9,9,9,9,9,5,5,5,7,7,7,7},
        {7,7,5,5,5,5,9,9,9,10,10,10,9,9,9,5,5,5,5,7,7,7,7},     
        {7,7,5,5,5,5,5,9,9,10,10,10,9,9,5,5,5,5,5,7,7,7,7},
        {7,7,5,5,5,5,5,5,9,10,10,10,9,5,5,5,5,5,5,7,7,7,7},
        //Escenario 2 148-167
        {3,3,3,3,3,3,3,3,3,10,10,10,3,3,3,3,3,3,3,3,3,3,3,3,3},
        {2,2,2,2,2,2,2,2,2,10,10,10,10,10,10,10,10,10,10,10,10,10,10},
        {2,2,2,2,2,2,2,2,2,10,10,10,10,10,10,10,10,10,10,10,10,10,10},
        {2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,10,10,10,10},
        {2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,10,10,10,10},
        {7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,10,10,10,10},
        {10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10},
        {10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10},       
        {10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10},
        {10,10,10,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2},
        {10,10,10,2,2,2,2,2,2,2,2,2,2,6,6,6,6,6,6,6,2,2,2,2},
        {10,10,10,10,10,10,10,10,10,10,10,2,2,6,8,8,6,8,8,6,2,2},     
        {10,10,10,10,10,10,10,10,10,10,10,2,2,6,8,8,6,8,8,6,2,2},
        {10,10,10,10,10,10,10,10,10,10,10,2,2,6,6,6,6,6,6,6,2,2},    
        {3,3,3,3,3,3,3,3,10,10,10,3,3,3,3,3,3,3,3,3,3,3,3,3},
        {9,9,9,9,9,9,9,9,10,10,10,9,9,9,9,9,9,9,9,9,9,9,9,9},
        {6,6,6,6,6,6,6,6,10,10,10,6,5,5,5,6,6,6,5,5,5,6,6,6},
        {3,3,3,3,6,5,6,5,10,10,10,6,5,5,5,6,6,6,5,5,5,6,6,6},
        {2,2,2,3,5,6,5,6,10,10,10,6,6,6,6,6,6,6,6,6,6,6,6,6},
        {2,2,2,3,3,3,3,1,10,10,10,7,7,7,7,7,7,7,7,7,7,7,7,7},
        //Escenario 1 168-182
        {2,2,2,2,2,2,3,1,10,10,10 ,7 ,7 ,7 ,7 ,7 ,7 ,7 ,7 ,7,7,7},
        {2,2,2,2,2,2,3,1,10,10,10,6,6,5,5,5,5,5,5,5,7,7,7},
        {2,2,2,2,2,2,3,1,10,10,10,6,6,2,2,2,2,2,2,2,7,7},
        {2,2,2,2,2,2,3,1,10,10,10,6,6,2,2,2,2,2,2,2,7,7},
        {3,3,3,3,3,3,3,1,10,10,10,6,6,2,2,2,2,2,2,2,7,7},
        {1,1,1,1,1,1,1,1,10,10,10,6,6,2,2,2,2,2,2,2,7,7},
        {10,10,10,10,10,10,7,10,10,10,10,6,6,2,2,10,10,10,2,2,7,7},
        {10,10,10,10,10,10,7,10,10,10,10,6,6,2,2,10,10,10,2,2,7,7},
        {10,10,10,10,10,10,10,10,10,10,10,6,6,2,2,10,10,10,2,2,7,7},
        {6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,7,7,7},
        {8,8,6,8,8,6,8,8,6,8,8,6,8,8,6,8,8,6,8,8,7,7},
        {8,8,6,8,8,6,8,8,6,8,8,6,8,8,6,8,8,6,8,8,7,7},
        {8,8,6,8,8,6,8,8,6,8,8,6,8,8,6,8,8,6,8,8,7,7},
        {7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7},
        {7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7},
    };

    @Override
    public void start(Stage stage) throws IOException {
      instancia=this;
      inicioPersonajes();
      primaryStage=stage;
      Parent rootMenu=loadFXML("Menu");
      scene = new Scene(rootMenu,700,480);

      primaryStage.setScene(scene);
      primaryStage.setTitle("SpriteDash");
      primaryStage.show();
    }

    public static Juego getInstancia(){
      return instancia;
    }
    public Scene getScene(){
      return scene;
    }

    public void comenzarJuego(){
      try{
        this.desplazamientoY=0;
        if(jugadorAct!=null){
          jugadorAct.setVidas(3);
          jugadorAct.setX(20);
          jugadorAct.setY(245);
          jugadorAct.setAnimacionActual("descanso");
        }
      inicializarComponentes();
      gestionEventos();
      scene.setRoot(root);
      cicloJuego();
      primaryStage.setTitle("SpriteDash");
      }catch(Exception e){
        e.printStackTrace();
      }
    }
    
    public void cicloJuego(){
        tiempoInicial=System.nanoTime();
         animationTimer = new AnimationTimer() {
             //Se ejecuta 60fps
            @Override
            public void handle(long tiempoActual) {
                double t = (tiempoActual-tiempoInicial)/1000000000.0;

               //System.out.println(t);
                actualizarEstado(t);
                painting();
            }
            
        };
        animationTimer.start(); 
    }
    public void actualizarEstado(double t){
      jugadorAnimado.mover();
      jugadorAnimado.calcularFrame(t);
      
      for(int i=0;i<proyectiles.size();i++){
        Arma a= proyectiles.get(i);
        if(a.isActivo()){
          a.mover();
        }else{
          proyectiles.remove(i);
          i--;
        }
      }

      for(int i=0;i<listaEnemigos.size();i++){
        Enemigo e= listaEnemigos.get(i);
        e.mover();
        e.calcularFrame(t);
        e.verificarImpacto();
        if (e.getVidas()<=0){
          puntuacion+=200;
          listaEnemigos.remove(i);
          i--;
        }
      }

    for (Item i : listaItems) {
        jugadorAnimado.verificarColisionesItem(i);
    }
    for(int i=0;i<listaObstaculos.size();i++){
      Obstaculo obs=listaObstaculos.get(i);
      if(obs.getY()>lienzo.getHeight()){
        listaObstaculos.remove(i);
        i--;
      }
    }

    for (Enemigo e : listaEnemigos) {
        if (jugadorAnimado.getBoundary().intersects(e.getBoundary())) {
          if (t > tiempoUltimoGolpe + duracionProteccion) {
                jugadorAnimado.setVidas(jugadorAnimado.getVidas() - 1);
                tiempoUltimoGolpe = t;
                puntuacion-=500;
                if(puntuacion<0){
                  puntuacion=0;
                }

                if (jugadorAnimado.getVidas() <= 0) {
                    mostrarPantallaPerder();
                    return; 
                }
            }
           }
         
    }
    int tamañoVisual=33;
    int yRelMapa=jugadorAnimado.getY()-desplazamientoY;
    int altoTotalMapa=tilemap.length*tamañoVisual;
    int desfaseY=(int)lienzo.getHeight()-altoTotalMapa;
    int filaActual=(yRelMapa-desfaseY)/tamañoVisual;
    if(filaActual<=5){
      mostrarPantallaGanador();
      return;
    }
    for(Obstaculo obs: listaObstaculos){
      if(jugadorAnimado.getBoundary().intersects(obs.getBoundary())){
        mostrarPantallaPerder();;
        return;
      }
    }
    if(jugadorAnimado.getVidas()<=0){
      mostrarPantallaPerder();
      return;
    }

     limiteSuperior();
    jugadorAnimado.calcularFrame(t);
      //fondo.mover();

    }

    public void inicioPersonajes(){
      personajes= new ArrayList<>();
      personajes.add(new JugadorAnimado(20, 245, "kirbySprite", 3, 3, "descanso", this));
    personajes.add(new JugadorAnimado(20, 245, "PikachuSprite2", 5, 3, "descanso", this));
    personajes.add(new JugadorAnimado(20, 245, "SonicSprites", 5, 3, "descanso", this));
    }

    public void mostrarPantallaPerder(){
      try{
        animationTimer.stop();
        FXMLLoader loader= new FXMLLoader(getClass().getResource("Ranking.fxml")); 
        Parent rootRanking= loader.load();
        RankingController rc=loader.getController();
        rc.setPuntuacionFinal(Juego.puntuacion);
        if(rc.comprobacionRanking(Juego.puntuacion)){
         scene.setRoot(rootRanking);
        }else{
        setRoot("Perder");
        }
      }catch(IOException e){
        e.printStackTrace();
      }
    }

    public void mostrarPantallaGanador(){
      try{
        animationTimer.stop();
        FXMLLoader loader=  new FXMLLoader(getClass().getResource("Ganador.fxml"));
        Parent rootGanador=loader.load();
        scene.setRoot(rootGanador);
        primaryStage.setTitle("FIN DEL JUEGO");
      }catch(IOException e){
        e.printStackTrace();
      }
    }
    public void reiniciarJuegoCompleto(){
      try{
        reiniciarJuego();
        comenzarJuego();
      }catch(Exception e){
        e.printStackTrace();
      }
    }

    public void seleccionarPersonaje(int indice){
      if(indice>=0 && indice<personajes.size()){
        this.jugadorAct=personajes.get(indice);
      }
    }

    public void limiteSuperior(){
      if(jugadorAnimado.getY()<limiteSuperior){
        int diferencia=limiteSuperior-jugadorAnimado.getY();
        jugadorAnimado.setY(limiteSuperior);
        desplazamientoY+=diferencia;

        for(Tile tile: tiles){
          tile.setY(tile.getY()+diferencia);
        }
        for(Item i: listaItems){
          i.setY(i.getY()+diferencia);
        }
        for(Enemigo e: listaEnemigos){
          e.setY(e.getY()+diferencia);
        }for(Obstaculo obs: listaObstaculos){
          obs.setY(obs.getY()+diferencia);
        }
      }
      int altoJugador=45;
      if(jugadorAnimado.getY()>lienzo.getHeight()-altoJugador){
        jugadorAnimado.setY((int)lienzo.getHeight()-altoJugador);

      }
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Juego.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {

        launch();
    }
    

    public void inicializarComponentes(){
        imagenes= new HashMap<String, Image>();
        cargarImagenes();
        root= new Group();
       // scene = new Scene(root, 700, 480);
        lienzo= new Canvas(700,480);
        root.getChildren().add(lienzo);
        graficos= lienzo.getGraphicsContext2D();
        int tamañoVisual=33;
        int altoTotalMapa=tilemap.length*tamañoVisual;
        int desfaseY=(int) lienzo.getHeight()-altoTotalMapa;
        listaItems=new ArrayList<>();
        listaObstaculos= new ArrayList<>();
        tiles=new ArrayList<Tile>();
        //i=0,j=8
        //Esto cambia por cada fila que se haga        
        int filaItem=14;
        int columnaItem=10;
        listaItems.add(new Item(calcularCoordenadaX(columnaItem),calcularCoordenadaY(filaItem),"heart",0,1,0));
        listaItems.add(new Item(300,150,"heart",0,1,0));
        listaItems.add(new Item(200,250,"heart",0,1,0));
        listaItems.add(new Item(550,250,"heart",0,2,0));
        listaEnemigos=new ArrayList<>();

        listaEnemigos.add(new Enemigo(calcularCoordenadaX(5),calcularCoordenadaY(154),"dee",1,"caminar",this,1));
        listaEnemigos.add(new Enemigo(calcularCoordenadaX(11), calcularCoordenadaY(154),"dee" , 1.8, "kingAnim", this, 2));
        listaEnemigos.add(new Enemigo(calcularCoordenadaX(14),calcularCoordenadaY(154),"dee",1.5,"caminar",this,1));
        
        
       // jugador= new Jugador(20,40,"goku",5,0);
       if(jugadorAct!=null){
        this.jugadorAnimado=jugadorAct;
       }else{
        this.jugadorAnimado= personajes.get(0);
       }
       // fondo= new Fondo(0,0,"background","background2",3)
        
        inicializarTiles();
        inicializarItems();
        reiniciarPosicionEnemigos();
        
    }

    public int calcularCoordenadaX(int columna){
      int tamañoVisual=33;
      return columna*tamañoVisual;
    }
    public int calcularCoordenadaY(int fila){
      int tamañoVisual=33;
      int altoTotalMapa=tilemap.length*tamañoVisual;
      int desfaseY=(int) lienzo.getHeight()-altoTotalMapa;
      return (fila*tamañoVisual)+desfaseY;
    }

    public void inicializarTiles(){
      
      // tiles= new ArrayList<Tile>();
      //  listaObstaculos= new ArrayList<Obstaculo>();
        tiles.clear();
        listaObstaculos.clear();
        int tamañoVisual=33;
        int altoTotalMapa= tilemap.length*tamañoVisual;
        int desfaseY=(int)lienzo.getHeight()-altoTotalMapa;
        double probObst=0.10;
        for(int i=0;i<tilemap.length;i++){
          for(int j=0;j<tilemap[i].length;j++){
            int valorCelda=tilemap[i][j];
            int xPos=j*tamañoVisual;
            int yPos=(i*tamañoVisual)+desfaseY;

            if(valorCelda==11){
              this.tiles.add(new Tile(10,xPos,yPos,"tilemap1",0,33,33));
              if(Math.random()<probObst){
              String imagenElegida= (Math.random()<0.5)? "obs1":"obs2";
              this.listaObstaculos.add(new Obstaculo(xPos, yPos, imagenElegida, 0));
            }
            }else if(valorCelda!=0){
              this.tiles.add(new Tile (valorCelda,xPos,yPos,"tilemap1",0,33,33));
            }

          }
        }
    }

    public void cargarImagenes(){
      imagenes.put("goku",new Image(getClass().getResource("/com/videojuego/Images/goku.png").toExternalForm()));
      imagenes.put("furioso",new Image(getClass().getResource("/com/videojuego/Images/goku-furioso.png").toExternalForm()));
//imagenes.put("background",new Image(getClass().getResource("/com/videojuego/Images/Background1.jpg").toExternalForm()));
  //     imagenes.put("background2",new Image(getClass().getResource("/com/videojuego/Images/Background2.jpg").toExternalForm()));
      imagenes.put("Kirby",new Image(getClass().getResource("/com/videojuego/Images/Kirby.png").toExternalForm()));
      imagenes.put("tilemap",new Image(getClass().getResource("/com/videojuego/Images/tilemap.png").toExternalForm()));
      imagenes.put("kirbySprite", new Image(getClass().getResource("/com/videojuego/Images/kirbySprite.png").toExternalForm()));
      imagenes.put("item", new Image(getClass().getResource("/com/videojuego/Images/item.png").toExternalForm()));
      imagenes.put("tilemap1",new Image(getClass().getResource("/com/videojuego/Images/TilemapGame.png").toExternalForm()));
      imagenes.put("heart",new Image(getClass().getResource("/com/videojuego/Images/heart.png").toExternalForm()));
      imagenes.put("blackHeart",new Image(getClass().getResource("/com/videojuego/Images/blackHeart.png").toExternalForm()));
      imagenes.put("dee",new Image(getClass().getResource("/com/videojuego/Images/WaddleDee2.png").toExternalForm()));
      imagenes.put("king",new Image(getClass().getResource("/com/videojuego/Images/KingDeeDee.png").toExternalForm()));
      imagenes.put("boss",new Image(getClass().getResource("/com/videojuego/Images/metaKnight.png").toExternalForm()));
      imagenes.put("arma",new Image(getClass().getResource("/com/videojuego/Images/star.png").toExternalForm()));
      imagenes.put("arma1",new Image(getClass().getResource("/com/videojuego/Images/item.png").toExternalForm()));
      imagenes.put("obs1", new Image(getClass().getResource("/com/videojuego/Images/obs1.png").toExternalForm()));
      imagenes.put("obs2",new Image(getClass().getResource("/com/videojuego/Images/obs2.png").toExternalForm()));
      imagenes.put("SonicSprite",new Image(getClass().getResource("/com/videojuego/Images/SonicSprite.png").toExternalForm()));
      imagenes.put("SonicSprite2",new Image(getClass().getResource("/com/videojuego/Images/SonicSprite2.png").toExternalForm()));
      imagenes.put("PikachuSprite2",new Image(getClass().getResource("/com/videojuego/Images/PikachuSprite2.png").toExternalForm()));
      imagenes.put("SonicSprites",new Image(getClass().getResource("/com/videojuego/Images/SonicSprites.png").toExternalForm()));
    }
     public void painting(){
      graficos.setFill(javafx.scene.paint.Color.WHITE);
      graficos.fillRect(0,0,lienzo.getWidth(),lienzo.getHeight());
       
      
      for(int i=0;i<tiles.size();i++){
        tiles.get(i).pintar(graficos);
      }
       //jugador.pintar(graficos);
       jugadorAnimado.pintar(graficos);
       for(Item i: listaItems){
        i.pintar(graficos);
       }

       for(Enemigo e: listaEnemigos){
        e.pintar(graficos);
       }
       for(Obstaculo obs: listaObstaculos){
        obs.pintar(graficos);
       }
       for(int i=0;i<proyectiles.size();i++){
        proyectiles.get(i).pintar(graficos);
       }
       double tiempoActual=(System.nanoTime()-tiempoInicial)/1000000000;
       boolean esInvulnerable= tiempoActual<tiempoUltimoGolpe+duracionProteccion;
       if(esInvulnerable){
        if((int)(tiempoActual*15)%2==0){
          jugadorAnimado.pintar(graficos);
        }

        for(int i=0;i<proyectiles.size();i++){
          proyectiles.get(i).pintar(graficos);
        }
       }
       
       //se pueden cambiar el tipo de letra y tamaño
       graficos.fillText("Puntuacion: "+puntuacion,75,20);
       graficos.fillText("Vidas: "+jugadorAnimado.getVidas(),20,20);

    }

     public boolean esMuro(int coordX, int coordY){
      int margen=4;
      double ancho= Math.max(0,jugadorAnimado.getAnchoImagen()-(margen*2));
      double alto= Math.max(0,jugadorAnimado.getAltoImagen()-(margen*2));
      javafx.geometry.Rectangle2D fJugador= new javafx.geometry.Rectangle2D(coordX+margen,coordY+margen,ancho,alto);
      
      for(Tile tile: tiles){
        if(tile.isEsSolido()){
          if(fJugador.intersects(tile.getBoundary())){
            return true;
          }
        }
      }
      return false;
    }

    public boolean esMuroEnemigo(int coordX,int coordY,Enemigo e){
      int margen=6;
      double ancho=Math.max(0,e.getAnchoImagen()-(margen*2));
      double alto=Math.max(0,e.getAltoImagen()-(margen*2));
      javafx.geometry.Rectangle2D fEnemigo= new javafx.geometry.Rectangle2D(coordX+margen,coordY+margen,ancho,alto);
      for(Tile tile: tiles){
        if(tile.isEsSolido() && fEnemigo.intersects(tile.getBoundary())){
          return true;
        }
      }
      return false;
    }
   
    public JugadorAnimado getJugadorAnimado(){
      return this.jugadorAnimado;
    }

    public void reiniciarJuego(){
      jugadorAnimado.setVidas(3);
      puntuacion=0;
      tiempoUltimoGolpe=0;
      desplazamientoY=0;
      jugadorAnimado.setX(20);
      jugadorAnimado.setY(245);
      jugadorAnimado.setAnimacionActual("descanso");
      inicializarTiles();
      inicializarItems();
      
      reiniciarPosicionEnemigos();
      System.out.println("Juego Reiniciado");
    }

   

    
    public void inicializarItems(){
      listaItems.clear();
      
    listaItems.add(new Item(calcularCoordenadaX(10), calcularCoordenadaY(14), "heart", 0, 1,100));
    listaItems.add(new Item(300, 150, "heart", 0, 1,100));
    listaItems.add(new Item(200, 250, "heart", 0, 1,100));
    listaItems.add(new Item(550, 240, "heart", 0, 2,100));
    listaItems.add(new Item(calcularCoordenadaX(10),calcularCoordenadaY(148),"heart",0,1,100));
    listaItems.add(new Item(calcularCoordenadaX(10),calcularCoordenadaY(130),"heart",0,2,100));
    listaItems.add(new Item(calcularCoordenadaX(9),calcularCoordenadaY(110),"heart",0,2,100));
    listaItems.add(new Item(calcularCoordenadaX(9),calcularCoordenadaY(105),"item",0,0,500));
    listaItems.add(new Item(calcularCoordenadaX(16),calcularCoordenadaY(71),"heart",0,2,100));
    listaItems.add(new Item(calcularCoordenadaX(16),calcularCoordenadaY(72),"item",0,0,500));
    listaItems.add(new Item(calcularCoordenadaX(2),calcularCoordenadaY(57),"heart",0,2,100));
    listaItems.add(new Item(calcularCoordenadaX(19),calcularCoordenadaY(61),"heart",0,2,100));
    listaItems.add(new Item(calcularCoordenadaX(14),calcularCoordenadaY(54),"heart",0,2,100));
    listaItems.add(new Item(calcularCoordenadaX(19),calcularCoordenadaY(49),"item",0,0,500));

    listaItems.add(new Item(calcularCoordenadaX(3),calcularCoordenadaY(163),"item",0,0,500));
    listaItems.add(new Item(calcularCoordenadaX(20),calcularCoordenadaY(119),"item",0,0,500));
    listaItems.add(new Item(calcularCoordenadaX(20),calcularCoordenadaY(121),"item",0,0,500));
    listaItems.add(new Item(calcularCoordenadaX(5),calcularCoordenadaY(92),"item",0,0,500));
    listaItems.add(new Item(calcularCoordenadaX(6),calcularCoordenadaY(72),"item",0,0,500));
    listaItems.add(new Item(calcularCoordenadaX(6),calcularCoordenadaY(73),"item",0,0,500)); 
    listaItems.add(new Item(calcularCoordenadaX(5),calcularCoordenadaY(52),"item",0,0,500));
    listaItems.add(new Item(calcularCoordenadaX(3),calcularCoordenadaY(32),"item",0,0,500));
    listaItems.add(new Item(calcularCoordenadaX(19),calcularCoordenadaY(32),"item",0,0,500));

    
    }

    public void reiniciarPosicionEnemigos(){
      listaEnemigos.clear();
      
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(5), calcularCoordenadaY(154), "dee", 1, "caminar", this, 2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(8), calcularCoordenadaY(154), "dee", 1.8, "caminar", this, 2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(20),calcularCoordenadaY(154),"dee",1.2,"caminar",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(20),calcularCoordenadaY(149) ,"dee",1,"caminar",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(11),calcularCoordenadaY(149) ,"dee",1,"caminar",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(6),calcularCoordenadaY(142) ,"king",2,"kingAnim",this,3));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(6),calcularCoordenadaY(135) ,"king",2,"kingAnim",this,3));      
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(7),calcularCoordenadaY(132) ,"king",2,"kingAnim",this,3));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(10),calcularCoordenadaY(125) ,"king",2,"kingAnim",this,3));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(19),calcularCoordenadaY(115),"boss",2,"bossAnim",this,10));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(19),calcularCoordenadaY(114),"boss",2,"bossAnim",this,10));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(19),calcularCoordenadaY(113),"boss",2,"bossAnim",this,10));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(4),calcularCoordenadaY(117),"king",1,"kingAnim",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(4),calcularCoordenadaY(114),"dee",1,"caminar",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(4),calcularCoordenadaY(112),"dee",1,"caminar",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(5),calcularCoordenadaY(112),"king",1,"kingAnim",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(6),calcularCoordenadaY(112),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(11),calcularCoordenadaY(100),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(11),calcularCoordenadaY(99),"dee",1,"caminar",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(11),calcularCoordenadaY(98),"dee",1,"caminar",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(5),calcularCoordenadaY(92),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(6),calcularCoordenadaY(92),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(7),calcularCoordenadaY(92),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(8),calcularCoordenadaY(92),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(9),calcularCoordenadaY(92),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(10),calcularCoordenadaY(92),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(12),calcularCoordenadaY(92),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(14),calcularCoordenadaY(92),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(16),calcularCoordenadaY(92),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(5),calcularCoordenadaY(86),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(6),calcularCoordenadaY(86),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(7),calcularCoordenadaY(86),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(8),calcularCoordenadaY(86),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(9),calcularCoordenadaY(86),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(10),calcularCoordenadaY(86),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(12),calcularCoordenadaY(86),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(14),calcularCoordenadaY(86),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(16),calcularCoordenadaY(86),"king",1,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(5),calcularCoordenadaY(64),"boss",2,"bossAnim",this,8));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(9),calcularCoordenadaY(64),"boss",2,"bossAnim",this,8));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(15),calcularCoordenadaY(64),"boss",2,"bossAnim",this,8));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(17),calcularCoordenadaY(60),"dee",2,"caminar",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(18),calcularCoordenadaY(60),"dee",2,"caminar",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(2),calcularCoordenadaY(60),"dee",2,"caminar",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(3),calcularCoordenadaY(60),"dee",2,"caminar",this,2));
        listaEnemigos.add(new Enemigo(calcularCoordenadaX(16),calcularCoordenadaY(57),"king",2,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(9),calcularCoordenadaY(54),"king",2,"kingAnim",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(13),calcularCoordenadaY(54),"dee",2,"caminar",this,2));
       listaEnemigos.add(new Enemigo(calcularCoordenadaX(16),calcularCoordenadaY(54),"dee",2,"caminar",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(19),calcularCoordenadaY(54),"dee",2,"caminar",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(7),calcularCoordenadaY(53),"king",2,"kingAnim",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(12),calcularCoordenadaY(53),"king",2,"kingAnim",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(15),calcularCoordenadaY(53),"king",2,"kingAnim",this,2));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(17),calcularCoordenadaY(53),"king",2,"kingAnim",this,2));

      listaEnemigos.add(new Enemigo(calcularCoordenadaX(3),calcularCoordenadaY(37),"dee",2,"caminar",this,3));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(7),calcularCoordenadaY(37),"dee",2,"caminar",this,3));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(11),calcularCoordenadaY(37),"dee",2,"caminar",this,3));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(15),calcularCoordenadaY(37),"dee",2,"caminar",this,3));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(18),calcularCoordenadaY(37),"dee",2,"caminar",this,3));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(3),calcularCoordenadaY(34),"king",2,"kingAnim",this,4));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(7),calcularCoordenadaY(34),"king",2,"kingAnim",this,4));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(11),calcularCoordenadaY(34),"king",2,"kingAnim",this,4));
     listaEnemigos.add(new Enemigo(calcularCoordenadaX(15),calcularCoordenadaY(34),"king",2,"kingAnim",this,4));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(18),calcularCoordenadaY(34),"king",2,"kingAnim",this,4));
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(3),calcularCoordenadaY(31),"boss",2,"bossAnim",this,6));      
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(7),calcularCoordenadaY(31),"boss",2,"bossAnim",this,6));                        
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(11),calcularCoordenadaY(31),"boss",2,"bossAnim",this,6));                        
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(15),calcularCoordenadaY(31),"boss",2,"bossAnim",this,6));                        
      listaEnemigos.add(new Enemigo(calcularCoordenadaX(18),calcularCoordenadaY(31),"boss",2,"bossAnim",this,6));                        

    }  

    public void gestionEventos(){
        //scene.setOnKeyPressed(new Evento());
        scene.setOnKeyPressed(new EventHandler<KeyEvent>(){

            @Override
            public void handle(KeyEvent evento) {
               
               switch(evento.getCode().toString()){
                 case "RIGHT":
                    derecha=true;
                    jugadorAnimado.setAnimacionActual("correr");
                    jugadorAnimado.setDireccion(1);
                    break; 
                 case "LEFT":
                    izquierda=true;
                    jugadorAnimado.setAnimacionActual("correr");
                    jugadorAnimado.setDireccion(-1);
                    break;
                 case "UP":
                    arriba=true;
                   // jugadorAnimado.setAnimacionActual("volar");
                   jugadorAnimado.setAnimacionActual("subir");
                    break;
                 case "DOWN" : 
                 jugadorAnimado.setAnimacionActual("bajar");
                 //jugadorAnimado.setAnimacionActual("volar");
                 abajo= true;
                 break;
                 case "SPACE":
                    //jugador.setVelocidad(7);
                    //jugador.setNombreImagen("furioso");
                    jugadorAnimado.disparar();
                    break;
                  case "X":
                    jugadorAnimado.setAnimacionActual("rodar");
                    break;
               }
            }
               
        });

        scene.setOnKeyReleased(new EventHandler<KeyEvent>() {
            
            //Este se ejecuta cuando se suelta una tecla
            @Override
            public void handle(KeyEvent evento) {
                switch(evento.getCode().toString()){
                 case "RIGHT":
                    jugadorAnimado.setAnimacionActual("descanso");
                    derecha=false;
                    
                    break; 
                 case "LEFT":
                    jugadorAnimado.setAnimacionActual("descanso");
                    izquierda=false;
                    break;
                 case "UP":
                    arriba=false;
                  //  jugadorAnimado.setAnimacionActual("volar");
                    break;
                 case "DOWN" :
                   // jugadorAnimado.setAnimacionActual("volar"); 
                 abajo= false;
                 break;
                 case "SPACE": 
                 //jugador.setVelocidad(3);
                 // jugador.setNombreImagen("goku");
                 jugadorAnimado.setVelocidad(3);
                 break;
                 case "X" :
                  jugadorAnimado.setAnimacionActual("descanso");

               }
            }
            
            
        });
    }

    
}