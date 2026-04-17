package com.videojuego.Clases;

import com.videojuego.Juego;

import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Obstaculo extends ObjetoJuego {
    public Obstaculo (int x, int y, String nombreImagen, double velocidad){
        super(x, y, nombreImagen, velocidad);
        Image img= Juego.imagenes.get(nombreImagen);
        if(img !=null){
            this.ancho=(int) img.getWidth();
            this.alto=(int) img.getHeight();
        }else{
            this.ancho=33;
            this.alto=33;
        }
        
    }

    @Override
    public void pintar(GraphicsContext graficos) {
       Image img= Juego.imagenes.get(nombreImagen);
       if(img !=null){
        graficos.drawImage(img,x,y);
       }
    }

    @Override
    public void mover() {
       
    }

    public Rectangle2D getBoundary(){
        return new Rectangle2D(x, y, ancho, alto);
    }
}
