package com.videojuego.Clases;

import com.videojuego.Juego;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Item extends ObjetoJuego {
private int cantidadVidas;
private boolean capturado=false;
private int puntuacion;
public Item(int x, int y, String nombreImagen, int velocidad, int cantidadVidas,int puntuacion){
    super(x, y, nombreImagen, velocidad);
    this.setCantidadVidas(cantidadVidas);
    this.puntuacion=puntuacion;
    this.ancho=(int)Juego.imagenes.get(nombreImagen).getWidth();
    this.alto=(int)Juego.imagenes.get(nombreImagen).getHeight();
}
@Override
public void pintar(GraphicsContext graficos) {
    if(this.capturado){
        return;
    }
graficos.drawImage(Juego.imagenes.get(nombreImagen), this.x,this.y);
//graficos.setStroke(Color.RED);
//graficos.strokeRect(x,y, ancho,alto);

}
@Override
public void mover() {
    
}

public Rectangle obtenerRectangulo(){
    return new Rectangle(x,y,ancho,alto);
}

public int getCantidadVidas(){
    return cantidadVidas;
}
public void setCantidadVidas(int cantidadVidas){
    this.cantidadVidas=cantidadVidas;
}
public int getPuntuacion(){
    return puntuacion;
}
public void setPuntuacion(int puntuacion){
  this.puntuacion=puntuacion;
}
public void setCapturado(boolean capturado){
    this.capturado=capturado;
}
public boolean isCapturado(){
    return capturado;
}
}
