package com.videojuego.Clases;
import java.util.HashMap;

import com.videojuego.Juego;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;

public class JugadorAnimado extends ObjetoJuego {
    
    private int vidas;
    private Juego claseJuego;
    private HashMap<String,Animacion> animaciones;
    private int xImagen;
    private int yImagen;
    private int anchoImagen;
    private int altoImagen;
    private String animacionActual;
    private int direccion=1;
    private String tipoPersonaje;
    public JugadorAnimado(int x , int y, String nombreImagen, int velocidad, int vidas,String animacionActual,Juego claseJuego){
        super(x, y, nombreImagen, velocidad);
        this.vidas=vidas;
        this.animacionActual=animacionActual;
        this.claseJuego=claseJuego;
        this.nombreImagen=nombreImagen;
        this.animaciones= new HashMap<>();
        inicioPersonaje();
    }
   
    private void inicioPersonaje(){
     if(nombreImagen.equals("kirbySprite")){
       animaciones.put("correr", new Animacion(0.1, new Rectangle[]{
        new Rectangle(5,440,47,55), 
        new Rectangle(70,442,52,45),
        new Rectangle(136,441,47,49), 
        new Rectangle(202,440,43,48),
        new Rectangle(265,440,49,49), 
        new Rectangle(333,441,51,47),
        new Rectangle(404,443,50,45), 
        new Rectangle (472,440,44,45)
            }));
        animaciones.put("descanso", new Animacion(0.1, new Rectangle[]{new Rectangle(0,0,42,40)}));
        
        animaciones.put("subir",new Animacion(0.1,new Rectangle[]{ new Rectangle(198,345,60,43),
        new Rectangle(133,350,61,55),}));

        animaciones.put("bajar",new Animacion(0.1,new Rectangle[]{new Rectangle(73,267,60,43),
          new Rectangle(550,260,54,52),}));

      animaciones.put("rodar",new Animacion(0.1,new Rectangle[]{ new Rectangle(73,267,60,43),
           new Rectangle(136,253,68,57),
           new Rectangle(218,258,57,52),
           new Rectangle(289,259,54,56),
           new Rectangle(350,251,64,61),
           new Rectangle(422,259,58,54),
           new Rectangle(485,251,64,59),
           new Rectangle(552,259,53,50),}));

     }else if(nombreImagen.equals("PikachuSprite2")){
      animaciones.put("descanso",new Animacion(0.1,new Rectangle[]{new Rectangle(208,18,45,47),
       }));
       animaciones.put("correr",new Animacion(0.1,new Rectangle[]{new Rectangle(206,81,44,44),
        new Rectangle(252,80,44,49),
        new Rectangle(296,82,42,41),
        new Rectangle(341,83,38,42),
       }));
       animaciones.put("subir",new Animacion(0.1,new Rectangle[]{new Rectangle(209,408,39,53),
        new Rectangle(299,268,38,64),
       }));
       animaciones.put("bajar",new Animacion(0.1,new Rectangle[]{new Rectangle(208,604,53,55),
        new Rectangle(265,608,51,46),
        new Rectangle(319,605,50,50),
        new Rectangle(373,605,53,52)
       }));
       animaciones.put("rodar", new Animacion(0.1,new Rectangle[]{new Rectangle(207,406,40,54),
        new Rectangle(250,413,49,43),
        new Rectangle(301,409,33,52),
        new Rectangle(335,407,49,48),
        
       }));
     }else if(nombreImagen.equals("SonicSprites")){
       animaciones.put("descanso",new Animacion(0.1,new Rectangle[]{new Rectangle(265,39,38,61)}));
        animaciones.put("correr",new Animacion(0.1,new Rectangle[]{new Rectangle(344,36,50,63),
          new Rectangle(395,38,44,60),
          new Rectangle(436,39,43,59),
          new Rectangle(479,39,53,58),
          new Rectangle(531,40,52,56)
        }));
        animaciones.put("subir",new Animacion(0.1, new Rectangle[]{new Rectangle(280,481,34,51),
          new Rectangle(666,739,32,49),
        }));
        animaciones.put("bajar",new Animacion(0.1,new Rectangle[]{new Rectangle(99,664,44,62),
          new Rectangle(145,664,42,63),
          new Rectangle(526,327,49,54),
        }));
        animaciones.put("rodar",new Animacion(0.1,new Rectangle[]{new Rectangle(699,130,45,46),
          new Rectangle(700,176,46,41),
          new Rectangle(798,219,42,44),
          new Rectangle(752,218,43,42)
        }));
     }

    }
    public void setVidas(int vidas){
        this.vidas=vidas;
    }
    public int getVidas(){
        return vidas;
    }
    public void setAnimacionActual(String animacionActual){
        this.animacionActual=animacionActual;
    }
    public String getAnimacionActual(){
        return animacionActual;
    }
    public void setDireccion(int direccion){
        this.direccion=direccion;
    }public int getDireccion(){
        return direccion;
    }public void setAnchoImagen(int anchoImagen){
        this.anchoImagen=anchoImagen;
    }public int getAnchoImagen() {
      return this.anchoImagen;
    }public void setAltoImagen(int altoImagen){
        this.altoImagen=altoImagen;
    }
    public int getAltoImagen() {
       return this.altoImagen;
    }

    public void inicializarAnimaciones(){
        //ArrayList<Rectangle> coordenadasCorrer= new ArrayList<Rectangle>();
        //coordenadasCorrer.add(new Rectangle(5,440,51,45));//5,440 //51x45
        //De aca se sacan las imagenes del sprite
        Rectangle coordenadasCorrer[]={
            new Rectangle(5,440,47,55),
            new Rectangle(70,442,52,45),
            new Rectangle(136,441,47,49),
            new Rectangle(202,440,43,48),
            new Rectangle(265,440,49,49),
            new Rectangle(333,441,51,47),
            new Rectangle(404,443,50,45),
            new Rectangle(472,440,44,45)

        };
        Animacion animacionCorrer= new Animacion(0.10,coordenadasCorrer);
        animaciones.put("correr",animacionCorrer);

        Rectangle coordenadasDescanso[]={
           new Rectangle(0,0,42,40),
        };
        
        Animacion animacionDescanso = new Animacion(0.1, coordenadasDescanso);
        animaciones.put("descanso",animacionDescanso);

        Rectangle coordenadasVolar[]={
           new Rectangle(412,152,74,69),
           new Rectangle(491,149,68,63),
        };
        Animacion animacionVolar= new Animacion(0.1,coordenadasVolar);
        animaciones.put("volar",animacionVolar);

        Rectangle coordenadasEspalda[]={

            new Rectangle(198,350,65,55),
            new Rectangle(133,350,61,55),
        };
        Animacion animacionEspalda= new Animacion(0.1, coordenadasEspalda);
        animaciones.put("subir",animacionEspalda);

        Rectangle coordenadasEnfrente[]={
          new Rectangle(73,267,60,43),
          new Rectangle(550,260,54,52),
        };

        Animacion animacionFrente= new Animacion(0.1,coordenadasEnfrente);
        animaciones.put("bajar",animacionFrente);

        Rectangle coordenadasRodar[]={
           new Rectangle(73,267,60,43),
           new Rectangle(136,253,68,57),
           new Rectangle(218,258,57,52),
           new Rectangle(289,259,54,56),
           new Rectangle(350,251,64,61),
           new Rectangle(422,259,58,54),
           new Rectangle(485,251,64,59),
           new Rectangle(552,259,53,50),
        };
        Animacion animacionRodar = new Animacion(0.1,coordenadasRodar);
        animaciones.put("rodar",animacionRodar);
    }
     
        

    
    public void calcularFrame(double t){
     Rectangle coordenadas= animaciones.get(animacionActual).calcularFrameActual(t);
     this.xImagen=(int)coordenadas.getX();
     this.yImagen=(int)coordenadas.getY();
     this.altoImagen=(int)coordenadas.getHeight();
     this.anchoImagen=(int)coordenadas.getWidth();
    }

    public Rectangle obtenerRectangle(){
        return new Rectangle(x,y,(anchoImagen)-10,altoImagen);
    }
    //Se ejecuta por cada iteracion del ciclo de juego
    @Override
    public void pintar(GraphicsContext graficos){
       Image img= Juego.imagenes.get(nombreImagen);
       // graficos.drawImage(img,xImagen,yImagen,anchoImagen,altoImagen,x+(direccion==-1?anchoImagen:0),y,direccion,altoImagen);
  
       if(direccion==1){
        graficos.drawImage(img, xImagen, yImagen, anchoImagen, altoImagen, x, y, anchoImagen, altoImagen);
       }else{
       graficos.drawImage(img, xImagen, yImagen, anchoImagen, altoImagen, x + anchoImagen, y, -anchoImagen, altoImagen);
       }
       
       //graficos.setStroke(Color.RED);
       //graficos.strokeRect(x,y,(anchoImagen)-10,altoImagen);
    }
     
    //Se ejecuta por cada iteracion del ciclo de juego
    @Override
    public void mover(){
      int nuevoX=this.x;
      int nuevoY=this.y;

      if(Juego.derecha && x<700-anchoImagen){
        nuevoX+= velocidad;
      }if(Juego.izquierda && x>0){
        nuevoX-=velocidad;
      }
      if(!claseJuego.esMuro(nuevoX,this.y)){
        this.x=nuevoX;
      }if(Juego.arriba){
        nuevoY-=velocidad;
      }if(Juego.abajo){
        nuevoY+=velocidad;
      }if(!claseJuego.esMuro(this.x, nuevoY)){
        this.y=nuevoY;
      }
    }

    public javafx.geometry.Rectangle2D getBoundary(){
        return new javafx.geometry.Rectangle2D(x, y, anchoImagen, altoImagen);
    }

    public void disparar(){
      int velocidadArma=10;
      int vx=0;
      int vy=0;
      if(Juego.arriba){
        vx=0;
        vy=-velocidadArma;
      }else{
        vx=direccion*velocidadArma;
        vy=0;
      }
     Juego.proyectiles.add(new Arma(this.x,this.y,vx,vy,"arma1",velocidadArma,0));
    }

    public void verificarColisionesItem(Item item){
      if(!item.isCapturado() && this.obtenerRectangle().getBoundsInLocal().intersects(item.obtenerRectangulo().getBoundsInLocal())){
        Juego.puntuacion+=item.getPuntuacion();
        this.vidas+=item.getCantidadVidas();
        item.setCapturado(true);
        //System.out.println("Estan colisionando");
      };
      //if(item.isCapturado() && this.obtenerRectangle().getBoundsInLocal().intersects(item.obtenerRectangulo().getBoundsInLocal()))
    }
}
