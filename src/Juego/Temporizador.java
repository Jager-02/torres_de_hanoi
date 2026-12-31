package Juego;

import PantallaPrincipal.PantallaPrincipal;

import javax.swing.*;

public class Temporizador extends Thread{

    JLabel temporizador;

    public Temporizador (JLabel temporizador){
        this.temporizador = temporizador;
    }

    public void run(){
        try{

            while(Juego.inicarTemporizador){
                Thread.sleep(1000);
                ejecutarTemporizador();
            }
            Juego.tiempoJuego = 0;

        }catch(Exception e){
            System.out.println("Excepcion en el hilo: " + e.getMessage());
        }
    }

    private void ejecutarTemporizador() {

        Juego.tiempoJuego--;
        Juego.cerrar = Juego.tiempoJuego;

        String textSeg="";

        if(Juego.tiempoJuego > -1){
            if(Juego.tiempoJuego<10){
                textSeg = "00" + Juego.tiempoJuego;
            }else if(Juego.tiempoJuego<100){
                textSeg = "0" + Juego.tiempoJuego;
            }else{
                textSeg = "" + Juego.tiempoJuego;
            }

            String reloj = textSeg;

            this.temporizador.setText(reloj);
        }

        if(Juego.tiempoJuego <= 0){

            Juego.inicarTemporizador = false;

            Juego.boton1.setEnabled(false);
            Juego.boton2.setEnabled(false);
            Juego.boton3.setEnabled(false);
            Juego.boton4.setEnabled(false);
            Juego.boton5.setEnabled(false);
            Juego.boton6.setEnabled(false);

        }

    }

}




