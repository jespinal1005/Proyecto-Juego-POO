package com.videojuego.Clases;

import com.videojuego.Juego;

import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Arma extends ObjetoJuego{
    private int direccion;
    private boolean activo;
    private int vx=0;
    private int vy=0;

    public Arma(int x, int y, int vx, int vy, String nombreImagen, double velocidad, int direccion){
        super(x,y,nombreImagen,velocidad);
        this.direccion=direccion;
        this.activo=true;
        this.ancho=20;
        this.alto=20;
        this.x=x;
        this.y=y;
        this.vx=vx;
        this.vy=vy;
    }

    public boolean isActivo(){
        return activo;
    }
    
    public void setActivo(boolean activo){
        this.activo=activo;
    }

    
    @Override
    public void pintar(GraphicsContext graficos) {
      if(activo){
        Image img= Juego.imagenes.get(nombreImagen);
        graficos.drawImage(img, x, y,ancho,alto);

      }
    }

    @Override
    public void mover() {
    
     this.x+=vx;
     this.y+=vy;
     if(this.x<0 || this.x>800 || this.y<0 || this.y>600){
        this.activo=false;
     }   
    }

    public Rectangle2D getBoundary(){
        return new Rectangle2D(x,y,ancho,alto);
    }

    public boolean verificarColision(Enemigo enemigo){
        return this.getBoundary().intersects(enemigo.getBoundary());
    }
    
}
