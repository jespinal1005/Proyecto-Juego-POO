package com.videojuego.Clases;

import com.videojuego.Juego;

import javafx.scene.canvas.GraphicsContext;

public class Tile extends ObjetoJuego {
    private int xImagen;
    private int yImagen;
    private int tipoTile;
    private boolean esSolido;
    
    public Tile(int tipoTile,int x, int y, String nombreImagen, int velocidad,int ancho,int alto){
        super(x, y, nombreImagen, velocidad);
        this.alto=alto;
        this.ancho=ancho;
        this.tipoTile= tipoTile;
        this.esSolido=(tipoTile==7 || tipoTile==2 || tipoTile==3 || tipoTile==5 || tipoTile==4);
        switch(tipoTile){
            //Tierra 
          case 1:
            this.xImagen=83;
            this.yImagen=282;
           break;
           //agua
          case 2: 
          this.xImagen=333;
          this.yImagen=183;
           break;
          //Piedra gris
           case 3: 
           this.xImagen=167;
           this.yImagen=233;
           break;
           //Rocas Negras
           case 4: 
           this.xImagen=0;
           this.yImagen=133;
           break;
           //pasto con flores
           case 5: 
           this.xImagen=83;
           this.yImagen=183;
           break;
           //pasto verde sin flores
            case 6:
            this.xImagen=0;
            this.yImagen=283 ;
            break;
         //Roca cafe
           case 7:
            this.xImagen=83;
            this.yImagen=133; 
           break;
          //jardin de flores
           case 8: 
           this.xImagen=0;
           this.yImagen=183;
           break;
           //enpiedrado
           case 9: 
           this.xImagen=166;
           this.yImagen=283;
           break;
           //camino prinicpal
           case 10:
            this.xImagen=249;
            this.yImagen=183;
            break;
            //camino negro
            //agua 
            case 12: 
            this.xImagen=333;
            this.yImagen=233;
            break;
        }
    }


    public void setXImagen(int xImagen){
        this.xImagen=xImagen;
    }
    public int getXImagen(){
        return xImagen;
    }
    public void setYImagen(int yImagen){
        this.yImagen=yImagen;
    }
    public int getYImagen(){
        return yImagen;
    }
    public boolean isEsSolido(){
        return esSolido;
    }
    public void setEsSolido(Boolean esSolido){
        this.esSolido=esSolido;
    }

    public javafx.geometry.Rectangle2D getBoundary(){
       return new javafx.geometry.Rectangle2D(x, y, ancho, alto);
    }

    @Override
    public void pintar(GraphicsContext graficos) {
        graficos.drawImage(Juego.imagenes.get(nombreImagen), this.xImagen, this.yImagen,this.ancho,this.alto,this.x,this.y,this.ancho,this.alto);
    }

    @Override
    public void mover() {
        
    }

}
