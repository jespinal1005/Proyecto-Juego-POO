package com.videojuego.Clases;

import com.videojuego.Juego;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Fondo extends ObjetoJuego {
    private String nombreImagen2;
    //private int x2;
    private int y2;
    
    public Fondo(int x, int y, String nombreImagen,String nombreImagen2, int velocidad) {
        super(x, y, nombreImagen, velocidad);
        this.nombreImagen2=nombreImagen2;
        this.ancho=(int)Juego.imagenes.get("background").getWidth();
        this.alto=(int)Juego.imagenes.get("background").getHeight();
        //this.x2=this.ancho+this.x;
        this.y2=this.alto+this.y;
    }

    @Override
    public void pintar(GraphicsContext graficos) {
        //Image imgb= Juego.imagenes.get(nombreImagen);
       // graficos.drawImage(imgb,x,y);
        //Image imgb= Juego.imagenes.get(nombreImagen);
        graficos.drawImage(Juego.imagenes.get(nombreImagen),x,y);
       // if(Juego.derecha || Juego.izquierda){
        //graficos.drawImage(Juego.imagenes.get(nombreImagen2),x2,y);
         if(Juego.arriba|| Juego.abajo){
            graficos.drawImage(Juego.imagenes.get(nombreImagen2),x,y2);
        }
    }

    @Override
    public void mover() {
      //  int dir = 0;
     //   if (Juego.derecha) dir = -velocidad;
     //   if (Juego.izquierda) dir = velocidad;

      //  x += dir;
       // x2 += dir;

        // Reposicionamiento infinito (Loop)
      //if (x <= -ancho) x = x2 + ancho;
      //  if (x >= ancho)  x = x2 - ancho;
      //  if (x2 <= -ancho) x2 = x + ancho;
      //  if (x2 >= ancho)  x2 = x - ancho;

        double dirY=0;
        if(Juego.arriba)dirY=velocidad;
        if(Juego.abajo)dirY=-velocidad;

        y+=dirY;
        y2+=dirY;

        if(y<=-alto) y= y2+alto;
        if(y>= alto) y=y2-alto;
        if(y2<= -alto) y2=y+alto;
        if(y2>=alto) y2=y-alto;
    
    }

    


    
    

     
}
