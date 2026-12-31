package PantallaPrincipal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

import Juego.*;


public class PantallaPrincipal extends JFrame{

    private JButton nuevoJuego;
    private JButton juegoAutomatico;
    private JButton top5;
    private JButton configuracion;
    private JButton salir;
    private JLabel titulo;
    private JPanel panel;

    public PantallaPrincipal(){

        this.setSize(1200,800);
        this.setTitle("Torres de Hanoi");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);


        panel();
        titulo();
        botones();
        setVisible(true);

    }

    private void panel(){
        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.getContentPane().add(panel);
        this.panel.setBackground(Color.white);
    }

    public void titulo(){

        ImageIcon titulo = new ImageIcon("src/Imagenes/Titulo.png");

        this.titulo = new JLabel(titulo);
        this.titulo.setBounds(400,75,titulo.getIconWidth(), titulo.getIconHeight());
        panel.add(this.titulo);

    }

    public void botones(){

        //Colocando la posicion y asignando un icono a el boton
        ImageIcon nuevoJuego = new ImageIcon("src/Imagenes/NuevoJuego.png");
        this.nuevoJuego = new JButton(nuevoJuego);
        this.nuevoJuego.setBackground(Color.white);
        this.nuevoJuego.setBorder(null);
        this.nuevoJuego.setBounds(468, 250, nuevoJuego.getIconWidth(), nuevoJuego.getIconHeight());

        //El oyente del boton para crear un nuevo juego
        this.nuevoJuego.addActionListener(this::actionPerformed);

        this.panel.add(this.nuevoJuego);

        //Colocando la posicion y asignando un icono a el boton
        ImageIcon juegoAutomatico = new ImageIcon("src/Imagenes/JuegoAutomatico.png");
        this.juegoAutomatico = new JButton(juegoAutomatico);
        this.juegoAutomatico.setBackground(Color.white);
        this.juegoAutomatico.setBorder(null);
        this.juegoAutomatico.setBounds(410,316, juegoAutomatico.getIconWidth(), juegoAutomatico.getIconHeight());

        this.juegoAutomatico.addActionListener(this::actionPerformed);
        this.panel.add(this.juegoAutomatico);

        ImageIcon top5 = new ImageIcon("src/Imagenes/Top5.png");
        this.top5 = new JButton(top5);
        this.top5.setBackground(Color.white);
        this.top5.setBorder(null);
        this.top5.setBounds(535,391, top5.getIconWidth(), top5.getIconHeight());

        this.top5.addActionListener(this::actionPerformed);
        this.panel.add(this.top5);

        ImageIcon configuracion = new ImageIcon("src/Imagenes/Configuracion.png");
        this.configuracion = new JButton(configuracion);
        this.configuracion.setBackground(Color.white);
        this.configuracion.setBorder(null);
        this.configuracion.setBounds(432,441, configuracion.getIconWidth(), configuracion.getIconHeight());

        //El oyente del boton para crear un nuevo juego
        this.configuracion.addActionListener(this::actionPerformed);

        this.panel.add(this.configuracion);

        ImageIcon salir = new ImageIcon("src/Imagenes/Salir.png");
        this.salir = new JButton(salir);
        this.salir.setBackground(Color.white);
        this.salir.setBorder(null);
        this.salir.setBounds(1035,700, salir.getIconWidth(), salir.getIconHeight());

        this.salir.addActionListener(this::actionPerformed);
        this.panel.add(this.salir);

    }

    //El oyente de los botones
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == this.nuevoJuego){

            Juego newGame = new Juego();
            newGame.setVisible(true);
            dispose();

        }
        if(e.getSource()== this.configuracion){

            Configuracion config = new Configuracion();
            config.setVisible(true);
            dispose();

        }

        if(e.getSource() == this.juegoAutomatico){

            JuegoAutomatico juegoAutom = new JuegoAutomatico();
            juegoAutom.setVisible(true);
            dispose();

        }

        if(e.getSource() == this.top5){
            Top5 top = new Top5();
            top.setVisible(true);
        }

        if(e.getSource() == this.salir){
            dispose();
            System.exit(0);
        }
    }

}



