package com.videojuego.Clases;

import java.lang.annotation.Retention;
import java.util.HashMap;

import com.videojuego.Juego;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;

public class Enemigo extends ObjetoJuego{
    private Juego claseJuego;
    private HashMap<String,Animacion> animaciones;
    private int xImagen;
    private int yImagen;
    private int anchoImagen;
    private int altoImagen;
    private String animacionActual;
    private int direccion=1;
    private int vidas;
    private boolean vivo=true;
    private double radioDeteccion=180.0;
    
    public Enemigo(int x, int y, String nombreImagen, double velocidad, String animacionActual, Juego claseJuego,int vidas){
        super(x,y,nombreImagen,velocidad);
        this.vidas=vidas;
        this.animacionActual=animacionActual;
        this.claseJuego=claseJuego;
        this.animaciones= new HashMap<>();
        inicializarAnimaciones();
    }

    public boolean isVivo(){
        return vivo;
    }

    
    public void inicializarAnimaciones(){
       Rectangle coordenadasCaminar[]={
        new Rectangle(12,6,41,49),
        new Rectangle(54,5,36,49),
        new Rectangle(91,5,38,48),
        new Rectangle(128,3,40,52),
        new Rectangle(169,3,39,53),
        new Rectangle(208,3,39,53),
        new Rectangle(248,6,37,50),
        new Rectangle(288,5,36,48),
        new Rectangle(325,3,40,51),
        new Rectangle(372,29,31,25),
        new Rectangle(403,26,31,30),
        new Rectangle(434,1,23,52),
        new Rectangle(458,29,34,39),
        new Rectangle(496,28,36,38),
        new Rectangle(536,27,34,40),
        new Rectangle(577,12,49,42),
        new Rectangle(628,4,41,48),
        };
        Animacion animCaminar= new Animacion(0.10,coordenadasCaminar);
        animaciones.put("caminar", animCaminar);
        
        Rectangle coordenadasKing[]={
            new Rectangle(0,690,52,63),
            new Rectangle(52,688,63,65),
            new Rectangle(114,673,55,80),
            new Rectangle(170,675,50,79),
            new Rectangle(220,673,70,79),
            new Rectangle(290,691,71,63),
            new Rectangle(364,705,49,50),
            new Rectangle(412,695,50,58),
            new Rectangle(464,689,43,66),
            new Rectangle(507,696,49,56),
            new Rectangle(556,697,53,56),
            };
            Animacion animKing= new Animacion(0.1, coordenadasKing);
            animaciones.put("kingAnim",animKing);
            
            Rectangle coordenadasBoss[]={
               new Rectangle(1,133,42,32),
               new Rectangle(51,135,31,29),
               new Rectangle(84,136,40,29),
               new Rectangle(131,137,52,27),
               new Rectangle(193,130,35,34),
               new Rectangle(276,136,39,28),
               new Rectangle(326,139,38,25),
               new Rectangle(369,136,39,27),
            };

            Animacion animBoss= new Animacion(0.1,coordenadasBoss);
            animaciones.put("bossAnim",animBoss);
        };
       
    

    public void calcularFrame(double t){
        Rectangle coordenadas=animaciones.get(animacionActual).calcularFrameActual(t);
        this.xImagen=(int) coordenadas.getX();
        this.yImagen=(int) coordenadas.getY();
        this.altoImagen=(int) coordenadas.getHeight();
        this.anchoImagen=(int) coordenadas.getWidth();
    }

    @Override
    public void pintar(GraphicsContext graficos) {
       Image img= Juego.imagenes.get(nombreImagen);
       double escala=1.1;
       double anchoPintado=anchoImagen*escala;
       double altoPintado=altoImagen*escala;
       if(direccion==1){
        graficos.drawImage(img,xImagen,yImagen, anchoImagen, altoImagen,x,y,anchoPintado,altoPintado);
       } else{
        graficos.drawImage(img, xImagen,yImagen,anchoImagen,altoImagen,x+anchoPintado,y,-anchoPintado,altoPintado);

       }
    }

    @Override
    public void mover() {
        int targetX= claseJuego.getJugadorAnimado().getX();
        int targetY=claseJuego.getJugadorAnimado().getY();
        
        double diferenciax=targetX-this.x;
        double diferenciaY=targetY-this.y;
        double distancia= Math.sqrt(Math.pow(diferenciax,2)+Math.pow(diferenciaY,2));

        if(distancia<radioDeteccion){
        int nuevoX=this.x;
        int nuevoY=this.y;
        if(this.x<targetX){
            nuevoX+=velocidad;
            this.direccion=1;
        }else if(this.x>targetX){
            nuevoX-= velocidad;
            this.direccion=-1;
        }if(this.y<targetY){
            nuevoY+=velocidad;
        }else if(this.y>targetY){
            nuevoY-=velocidad;
        }if(!claseJuego.esMuroEnemigo(nuevoX,this.y,this)){
            this.x=nuevoX;
        }if(!claseJuego.esMuroEnemigo(this.x, nuevoY, this)){
            this.y=nuevoY;
        }
       }
    }

    public void verificarImpacto(){
        for(Arma a: Juego.proyectiles){
            if(a.isActivo() && this.getBoundary().intersects(a.getBoundary())){
                a.setActivo(false);
                this.vidas--;

                if(this.vidas<=0){
                    this.vivo=false;
                }
            }
        }
    }
    public int getAnchoImagen(){
        return anchoImagen;
    }
    public int getAltoImagen(){
        return altoImagen;
    }
    public int getVidas(){
        return vidas;
    }
    public javafx.geometry.Rectangle2D getBoundary(){
        return new javafx.geometry.Rectangle2D(x, y, anchoImagen, altoImagen);
    }
    
}
