package Juego;

import PantallaPrincipal.PantallaPrincipal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Configuracion extends JFrame {

    private JLabel configuracion;
    private JLabel cantidadDiscos;
    private JLabel tiempoPartida;
    private JPanel panel;
    private JButton guardar;
    private JButton salir;
    private JTextField tiempo;
    private JComboBox discos;

    static public String noDiscos="3";

    static int temporizador=120;

    public Configuracion(){
        this.setSize(1200,800);
        this.setTitle("Torres De Hanoi");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        panel();
        titulo();
        botones();
        tiempo();
        discos();

    }

    public void panel(){

        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.getContentPane().add(panel);
        this.panel.setBackground(Color.white);

    }

    public void titulo(){

        ImageIcon configuracion = new ImageIcon("src/Imagenes/Configuracion.png");
        this.configuracion = new JLabel(configuracion);
        this.configuracion.setBounds(420,100,configuracion.getIconWidth(), configuracion.getIconHeight());
        panel.add(this.configuracion);

        ImageIcon cantidadDiscos = new ImageIcon("src/Imagenes/CantidadDeDiscos.png");
        this.cantidadDiscos = new JLabel(cantidadDiscos);
        this.cantidadDiscos.setBounds(50,230,cantidadDiscos.getIconWidth(), cantidadDiscos.getIconHeight());
        panel.add(this.cantidadDiscos);

        ImageIcon tiempoPartida = new ImageIcon("src/Imagenes/TiempoDePartida.png");
        this.tiempoPartida = new JLabel(tiempoPartida);
        this.tiempoPartida.setBounds(720,230,tiempoPartida.getIconWidth(),tiempoPartida.getIconHeight());
        panel.add(this.tiempoPartida);

    }

    public void botones(){

        ImageIcon guardar = new ImageIcon("src/Imagenes/Guardar.png");
        this.guardar = new JButton(guardar);
        this.guardar.setBounds(515,670,guardar.getIconWidth(), guardar.getIconHeight());
        this.guardar.setBackground(Color.white);
        this.guardar.setBorder(null);

        this.guardar.addActionListener(this::ActionPerformed);
        panel.add(this.guardar);

        ImageIcon salir = new ImageIcon("src/Imagenes/Salir.png");
        this.salir = new JButton(salir);
        this.salir.setBounds(1035,670,salir.getIconWidth(),salir.getIconHeight());
        this.salir.setBackground(Color.white);
        this.salir.setBorder(null);

        this.salir.addActionListener(this::ActionPerformed);
        panel.add(this.salir);

    }

    public void tiempo(){

        this.tiempo = new JTextField();
        this.tiempo.setText("120");
        this.tiempo.setBounds(765,290,300,40);
        this.tiempo.setBackground(Color.WHITE);
        this.tiempo.setFont(new Font("Agency FB",Font.BOLD,36));
        this.panel.add(this.tiempo);
    }

    public void discos(){

        this.discos = new JComboBox();
        this.discos.setBounds(90,290,315,40);
        this.discos.setBackground(Color.WHITE);
        this.discos.setFont(new Font("Agency FB",Font.BOLD,36));
        this.discos.setBorder(null);
        this.discos.addItem("3");
        this.discos.addItem("4");
        this.discos.addItem("5");
        this.discos.addItem("6");
        this.discos.addItem("7");

        this.discos.addActionListener(this::ActionPerformed);

        panel.add(this.discos);
    }

    public void ActionPerformed(ActionEvent e){
        if(e.getSource() == this.guardar){
            temporizador = Integer.parseInt(this.tiempo.getText());
        }

        if(e.getSource() == this.salir){
            PantallaPrincipal returnMenu = new PantallaPrincipal();
            returnMenu.setVisible(true);
            dispose();
        }

        if(e.getSource() == this.discos){

            noDiscos = (String) this.discos.getSelectedItem();
        }
    }
}
