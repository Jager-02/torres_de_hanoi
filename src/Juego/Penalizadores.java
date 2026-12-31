package Juego;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Penalizadores extends JButton implements Runnable {

    private int y = 70;

    JButton potenciador;
    JButton debilitador;
    JPanel panelPen;

    Boolean activado = true;

    Thread hilo1;

    public Penalizadores(JPanel panel) {

        this.panelPen = panel;

        ImageIcon potenciador = new ImageIcon("src/Imagenes/Potenciador.png");

        this.potenciador = new JButton();
        this.potenciador.setIcon(new ImageIcon(potenciador.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)));
        this.potenciador.setBackground(Color.white);
        this.potenciador.setBorder(null);
        this.potenciador.setSize(50, 50);
        this.potenciador.setLocation(40, y);
        this.potenciador.addActionListener(this::ActionPerformed);
        panelPen.add(this.potenciador);

        ImageIcon debilitador = new ImageIcon("src/Imagenes/Debilitador.png");

        this.debilitador = new JButton();
        this.debilitador.setIcon(new ImageIcon(debilitador.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)));
        this.debilitador.setBackground(Color.white);
        this.debilitador.setBorder(null);
        this.debilitador.setBounds(100, y, 50, 50);
        this.debilitador.addActionListener(this::ActionPerformed);
        panelPen.add(this.debilitador);


    }

    private void ActionPerformed(ActionEvent e) {

        if (this.debilitador == e.getSource()) {
            Juego.tiempoJuego = Juego.tiempoJuego - 10;
        }

        if (this.potenciador == e.getSource()) {
            Juego.tiempoJuego = Juego.tiempoJuego + 10;
        }
        if (this.debilitador == e.getSource()) {
            Juego.tiempoJuego = Juego.tiempoJuego - 10;
        }

        if (this.potenciador == e.getSource()) {
            Juego.tiempoJuego = Juego.tiempoJuego + 10;
        }

    }

    @Override
    public void run() {

        while(Juego.abrirJuego){

            while(Juego.tiempoJuego>0){

                y++;

                this.potenciador.setLocation(40, y);
                this.debilitador.setLocation(40, y);

                if (activado) {
                    this.potenciador.setVisible(true);
                    this.debilitador.setVisible(false);
                    this.activado = false;
                } else {
                    this.potenciador.setVisible(false);
                    this.debilitador.setVisible(true);
                    this.activado = true;
                }

                try {
                    hilo1.sleep(150);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                if(y>550){
                    y=70;
                }
            }

        }
    }
}


