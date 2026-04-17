package com.videojuego.Clases;

import javafx.scene.canvas.GraphicsContext;

public abstract class ObjetoJuego {
    protected int x;
    protected int y;
    protected String nombreImagen;
    protected double velocidad;
    protected int ancho;
    protected int alto;
    

    public ObjetoJuego(int x, int y, String nombreImagen, double velocidad){
        this.x=x;
        this.y=y;
        this.nombreImagen=nombreImagen;
        this.velocidad=velocidad;
    }

    public void setX(int x){
      this.x=x;
    }
    public int getX(){
        return x;
    }
    public void setY(int y){
        this.y=y;
    }
    public int getY(){
        return y;
    }
    public void setNombreImagen(String nombreImagen){
        this.nombreImagen=nombreImagen;
    }
    public String getNombreImagen(){
        return nombreImagen;
    }
    public void setVelocidad(int velocidad){
        this.velocidad=velocidad;
    }
    public double getVelocidad(){
        return velocidad;
    }
    public void setAncho(int ancho){
      this.ancho=ancho;
    }
    public int getAncho(){
        return ancho;
    }
    public void setAlto(int alto){
        this.alto=alto;
    }
    public int getAlto(){
        return alto;
    }


   public abstract void pintar(GraphicsContext graficos);

   public abstract void mover();
   
}
