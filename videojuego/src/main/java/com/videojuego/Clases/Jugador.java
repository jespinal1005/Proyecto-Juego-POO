package com.videojuego.Clases;

import com.videojuego.Juego;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Jugador extends ObjetoJuego {
    
    private int vidas;
    public Jugador(int x , int y, String nombreImagen, int velocidad, int vidas){
        super(x, y, nombreImagen, velocidad);
        this.vidas=vidas;
    }
   
    public void setVidas(int vidas){
        this.vidas=vidas;
    }
    public int getVidas(){
        return vidas;
    }
    
    //Se ejecuta por cada iteracion del ciclo de juego
    @Override
    public void pintar(GraphicsContext graficos){
        Image img= Juego.imagenes.get(nombreImagen);
        graficos.drawImage(img,x,y);
    }
     
    //Se ejecuta por cada iteracion del ciclo de juego
    @Override
    public void mover(){
      if(x>640){
        x=-80;
      }

     if(Juego.derecha){
       x+=velocidad;
     }if(Juego.izquierda){
        x-=velocidad;
     }if(Juego.arriba){
        y-=velocidad;
     }if(Juego.abajo){
        y+=velocidad;
     }
    }
}
