package Juego;

import PantallaPrincipal.PantallaPrincipal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Juego extends JFrame {

    private JLabel tiempoTitulo;
    private JLabel movimientosTitulo;

    private JLabel torre1;
    private JLabel torre2;
    private JLabel torre3;

    public JLabel tiempo;
    public JLabel cont;

    static JButton boton1;
    static JButton boton2;
    static JButton boton3;
    static JButton boton4;
    static JButton boton5;
    static JButton boton6;
    static JButton salir;

    static JPanel panel;

    private int numeroDiscos = Integer.parseInt(Configuracion.noDiscos);
    static int tiempoJuego = 0;
    static int contador = 0;
    static int torreInicial = 0;
    static int torreFinal = 0;
    static int cerrar=Configuracion.temporizador;

    static boolean inicarTemporizador = false;
    static boolean abrirJuego = true;

    static JPanel discos[] = new JPanel[8];
    static JLabel etiquetasDeDiscos[] = new JLabel[8];

    //Cada espacio indica la posicion de la torre de hanoi 1, 2 y 3
    int torres[] = {210,510,810};

    int noDiscos[] = {8,0,0};

    int discoEnTorre[][] = {{8,7,6,5,4,3,2,1},{8,0,0,0,0,0,0,0},{8,0,0,0,0,0,0,0}};

    static Color colores[] = {

            new Color(60,60,60),
            new Color(184,0,251),
            new Color(13,51,204),
            new Color(0,207,255),
            new Color(0,143,16),
            new Color(255,216,0),
            new Color(255,143,0),
            new Color(255,0,0),

    };

    public Juego() {
        this.setSize(1200, 630);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("Torres De Hanoi");

        panel();
        etiquetas();
        discos();
        torres();
        flechas();
        salir();
        tiempo();
        movimimientos();
        contador();

        //Hilos de el contador y las penalizaciones
        Temporizador tempInicia = new Temporizador(tiempo);
        Penalizadores penaliz = new Penalizadores(panel);
        Thread penalizar = new Thread(penaliz);

        if (abrirJuego) {
            inicarTemporizador = true;

        }

        if (inicarTemporizador) {
            penalizar.start();
            tempInicia.start();

        }
    }

    public void panel() {

        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.getContentPane().add(panel);
        this.panel.setBackground(Color.WHITE);

    }

    public void etiquetas() {

        ImageIcon tiempo = new ImageIcon("src/Imagenes/Tiempo.png");
        this.tiempoTitulo = new JLabel(tiempo);
        this.tiempoTitulo.setBounds(0, 0, tiempo.getIconWidth(), tiempo.getIconHeight());
        panel.add(this.tiempoTitulo);

        ImageIcon movimientos = new ImageIcon("src/Imagenes/Movimientos.png");
        this.movimientosTitulo = new JLabel(movimientos);
        this.movimientosTitulo.setBounds(120, 0, movimientos.getIconWidth(), movimientos.getIconHeight());
        panel.add(this.movimientosTitulo);

    }

    public void torres() {

        ImageIcon torre1 = new ImageIcon("src/Imagenes/Torre.png");
        this.torre1 = new JLabel(torre1);
        this.torre1.setBounds(150, 100, torre1.getIconWidth(), torre1.getIconHeight());
        panel.add(this.torre1);

        ImageIcon torre2 = new ImageIcon("src/Imagenes/Torre.png");
        this.torre2 = new JLabel(torre2);
        this.torre2.setBounds(450, 100, torre2.getIconWidth(), torre2.getIconHeight());
        panel.add(this.torre2);

        ImageIcon torre3 = new ImageIcon("src/Imagenes/Torre.png");
        this.torre3 = new JLabel(torre3);
        this.torre3.setBounds(750, 100, torre3.getIconWidth(), torre3.getIconHeight());
        panel.add(this.torre3);

    }

    public void discos() {

        int altura = 421 - (30 * numeroDiscos);
        int ancho = 70;
        noDiscos[0] = numeroDiscos;

        for (int i = 1; i <= numeroDiscos; i++) {

            int x = torres[0] + (10 *(9-i));

            discoEnTorre[0][noDiscos[0] - i + 1] = i;
            discos[i] = new JPanel();
            discos[i].setBackground(colores[i]);
            discos[i].setBounds(x, altura,ancho,30);

            altura += discos[i].getHeight();
            ancho += 20;

            etiquetasDeDiscos[i] = new JLabel(String.valueOf(i));
            etiquetasDeDiscos[i].setBackground(colores[i]);
            etiquetasDeDiscos[i].setForeground(Color.white);
            etiquetasDeDiscos[i].setBounds(x+ancho,10,20,10);

            discos[i].add(etiquetasDeDiscos[i]);
            panel.add(discos[i]);
        }


    }

    public void flechas(){

        ImageIcon boton1 = new ImageIcon("src/Imagenes/FlechaIzquierda.png");
        this.boton1 = new JButton(boton1);
        this.boton1.setBounds(260,450,70, 70);
        this.boton1.setBackground(Color.WHITE);
        this.boton1.setBorder(null);
        this.boton1.addActionListener(this::ActionPerformed);
        panel.add(this.boton1);

        ImageIcon boton2 = new ImageIcon("src/Imagenes/FlechaDerecha.png");
        this.boton2 = new JButton(boton2);
        this.boton2.setBounds(330,450,70, 70);
        this.boton2.setBackground(Color.WHITE);
        this.boton2.setBorder(null);
        this.boton2.addActionListener(this::ActionPerformed);
        panel.add(this.boton2);

        ImageIcon boton3 = new ImageIcon("src/Imagenes/FlechaIzquierda.png");
        this.boton3 = new JButton(boton3);
        this.boton3.setBounds(560,450,70, 70);
        this.boton3.setBackground(Color.WHITE);
        this.boton3.setBorder(null);
        this.boton3.addActionListener(this::ActionPerformed);
        panel.add(this.boton3);

        ImageIcon boton4 = new ImageIcon("src/Imagenes/FlechaDerecha.png");
        this.boton4 = new JButton(boton4);
        this.boton4.setBounds(630,450,70, 70);
        this.boton4.setBackground(Color.WHITE);
        this.boton4.setBorder(null);
        this.boton4.addActionListener(this::ActionPerformed);
        panel.add(this.boton4);

        ImageIcon boton5 = new ImageIcon("src/Imagenes/FlechaIzquierda.png");
        this.boton5 = new JButton(boton5);
        this.boton5.setBounds(860,450,70, 70);
        this.boton5.setBackground(Color.WHITE);
        this.boton5.setBorder(null);
        this.boton5.addActionListener(this::ActionPerformed);
        panel.add(this.boton5);

        ImageIcon boton6 = new ImageIcon("src/Imagenes/FlechaDerecha.png");
        this.boton6 = new JButton(boton6);
        this.boton6.setBounds(930,450,70, 70);
        this.boton6.setBackground(Color.WHITE);
        this.boton6.setBorder(null);
        this.boton6.addActionListener(this::ActionPerformed);
        panel.add(this.boton6);

    }

    public void salir(){

        ImageIcon salir = new ImageIcon("src/Imagenes/Salir.png");
        this.salir = new JButton(salir);
        this.salir.setBounds(1060,550,salir.getIconWidth(),salir.getIconHeight());
        this.salir.setBackground(Color.white);
        this.salir.setBorder(null);
        this.salir.addActionListener(this::ActionPerformed);
        panel.add(this.salir);

    }

    public void tiempo(){

        tiempoJuego = Configuracion.temporizador;
        this.tiempo = new JLabel();
        this.tiempo.setText(Integer.toString(tiempoJuego));
        this.tiempo.setBounds(38,30,30,20);
        panel.add(this.tiempo);

    }

    public void contador(){
        this.cont = new JLabel();
        this.cont.setText("000");
        this.cont.setBounds(160,30,30,20);
        panel.add(this.cont);
    }

    public void ActionPerformed(ActionEvent e){

        if(this.salir == e.getSource()){

            PantallaPrincipal regresarMenu = new PantallaPrincipal();
            regresarMenu.setVisible(true);
            inicarTemporizador = false;
            contador = 0;
            dispose();

        }

        if(this.boton1 == e.getSource()){

            torreInicial = 0;
            torreFinal = 2;
            moverDiscos();

        }else if(this.boton2 == e.getSource()){

            torreInicial = 0;
            torreFinal = 1;
            moverDiscos();

        }else if(this.boton3 == e.getSource()){

            torreInicial = 1;
            torreFinal = 0;
            moverDiscos();

        }else if(this.boton4 == e.getSource()){

            torreInicial = 1;
            torreFinal = 2;
            moverDiscos();

        }else if(this.boton5 == e.getSource()){

            torreInicial = 2;
            torreFinal = 1;
            moverDiscos();

        }else if(this.boton6 == e.getSource()){

            torreInicial = 2;
            torreFinal = 0;
            moverDiscos();

        }

    }

    public void moverDiscos(){

        int torreAlta = discoEnTorre[torreInicial][noDiscos[torreInicial]];

        if(noDiscos[torreInicial]>0){
            if(torreAlta < discoEnTorre[torreFinal][noDiscos[torreFinal]]){
                int x = torres[torreFinal] + (10 * (9 - torreAlta));
                int y = 421 - (noDiscos[torreFinal] * 30) - 30;
                int ancho = 70 + (20 * (torreAlta - 1));

                noDiscos[torreInicial] -= 1;
                noDiscos[torreFinal] += 1;
                discoEnTorre[torreFinal][noDiscos[torreFinal]] = torreAlta;
                discos[torreAlta].setBounds(x,y,ancho,30);
            }
        }
        if(noDiscos[2] == numeroDiscos){
            PantallaPrincipal menu = new PantallaPrincipal();
            GuardarJugador jugador = new GuardarJugador();
            dispose();
        }

    }

    public void movimimientos(){

        MouseListener movimientos = new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                contador++;

                String conteo = "";
                if(contador<10){
                    conteo = "00" + contador;
                }else if(contador<99){
                    conteo = "0" + contador;
                }else{
                    conteo = "" + contador;
                }
                cont.setText(conteo);
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }
        };

        boton1.addMouseListener(movimientos);
        boton2.addMouseListener(movimientos);
        boton3.addMouseListener(movimientos);
        boton4.addMouseListener(movimientos);
        boton5.addMouseListener(movimientos);
        boton6.addMouseListener(movimientos);
    }

}
