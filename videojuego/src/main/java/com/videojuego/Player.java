package com.videojuego;

public class Player {
    private String nombreJugador;
    private String usuarioJugador;
    private int puntuacion;

    public Player(String nombreJugador,String usuarioJugador,int puntuacion){
        this.nombreJugador=nombreJugador;
        this.usuarioJugador=usuarioJugador;
        this.puntuacion=puntuacion;
    }
    public void setNombreJugador(String nombreJugador){
        this.nombreJugador=nombreJugador;
    }
    public String getNombreJugador(){
        return nombreJugador;
    }
    public void setUsuarioJugador(String usuarioJugador){
        this.usuarioJugador=usuarioJugador;
    }
    public String getUsuarioJugador(){
        return usuarioJugador;
    }
    public void setPuntuacion(int puntuacion){
        this.puntuacion=puntuacion;
    }
    public int getPuntuacion(){
        return puntuacion;
    }
    public String toString(){
        return nombreJugador+","+usuarioJugador+","+puntuacion;
    }
    public String toCSV(){
        return nombreJugador+","+usuarioJugador+","+puntuacion;
    }
}
