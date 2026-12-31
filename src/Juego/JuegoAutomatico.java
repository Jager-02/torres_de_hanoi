package Juego;

import PantallaPrincipal.PantallaPrincipal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class JuegoAutomatico extends JFrame{

    private JPanel panel;

    private JLabel titulo;
    private JLabel discos;
    private JLabel movimientos;
    private JLabel noDiscos;
    private JLabel cont;


    static JTextArea bitacora;


    private JButton iniciar;
    private JButton regresar;

    String cantidadDiscos;

    int torre1 =1, torre2 =2, torre3=3;
    int contador = 0;
    String conteo;

    public JuegoAutomatico(){
        this.setSize(1200,700);
        this.setTitle("Torre de Hanoi");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        panel();
        etiquetas();
        bitacora();
        botones();
        contador();

    }

    public void panel(){

        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.getContentPane().add(panel);
        this.panel.setBackground(Color.white);

    }

    public void etiquetas(){

        ImageIcon titulo = new ImageIcon("src/Imagenes/JuegoAutomatico.png");
        this.titulo = new JLabel(titulo);
        this.titulo.setBounds(400,20,titulo.getIconWidth(),titulo.getIconHeight());
        panel.add(this.titulo);

        ImageIcon discos = new ImageIcon("src/Imagenes/Discos.png");
        this.discos = new JLabel();
        this.discos.setIcon(new ImageIcon(discos.getImage().getScaledInstance(60,60,Image.SCALE_SMOOTH)));
        this.discos.setBounds(60,135,60,60);
        panel.add(this.discos);

        ImageIcon movimientos = new ImageIcon("src/Imagenes/Movimientos.png");
        this.movimientos = new JLabel(movimientos);
        this.movimientos.setBounds(150,140, movimientos.getIconWidth(), movimientos.getIconHeight());
        panel.add(this.movimientos);

        cantidadDiscos = Configuracion.noDiscos;
        this.noDiscos = new JLabel(cantidadDiscos);
        this.noDiscos.setBounds(85,175,10,10);
        panel.add(this.noDiscos);

    }

    public void bitacora(){

        this.bitacora = new JTextArea();
        this.bitacora.setBackground(Color.LIGHT_GRAY);
        this.bitacora.setLineWrap(true);

        JScrollPane scroll = new JScrollPane(this.bitacora,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setBounds(60,220,1100,300);
        panel.add(scroll);
    }

    public void botones(){

        ImageIcon inicar = new ImageIcon("src/Imagenes/Iniciar.png");
        this.iniciar = new JButton();
        this.iniciar.setBackground(Color.white);
        this.iniciar.setBorder(null);
        this.iniciar.setIcon(new ImageIcon(inicar.getImage().getScaledInstance(144,23,Image.SCALE_SMOOTH)));
        this.iniciar.setBounds(825,600, 144, 23);

        this.iniciar.addActionListener(this::ActionPerformed);

        panel.add(this.iniciar);

        ImageIcon regresar = new ImageIcon("src/Imagenes/Regresar.png");
        this.regresar = new JButton();
        this.regresar.setBackground(Color.white);
        this.regresar.setBorder(null);
        this.regresar.setIcon(new ImageIcon(regresar.getImage().getScaledInstance(165,23,Image.SCALE_SMOOTH)));
        this.regresar.setBounds(994,600,165,23);

        this.regresar.addActionListener(this::ActionPerformed);

        panel.add(this.regresar);

    }

    public void juego(int discos, int origen, int auxiliar, int destino){

        if(discos == 1){

            this.bitacora.append("Se movió el disco #" + origen + " del poste #" + destino + "\n\n");

        }else{

            juego(discos-1, origen, destino, auxiliar);
            this.bitacora.append("Se movió el disco #" + origen + " del poste #" + destino+ "\n\n");
            juego(discos-1, auxiliar, origen, destino);

        }
        contador++;
    }

    public void contador(){

        this.cont = new JLabel();
        this.cont.setText("000");
        this.cont.setBounds(185,175,40,10);
        panel.add(this.cont);

    }

    public void conteo(){

        this.cont.setText(String.format("%03d", contador));

    }

    public void ActionPerformed(ActionEvent e){

        if(e.getSource() == this.iniciar){
            juego(Integer.parseInt(Configuracion.noDiscos),this.torre1,this.torre2,this.torre3);
            this.bitacora.append("El juego finalizó");
            conteo();
        }

        if(e.getSource() == this.regresar){
            PantallaPrincipal menu = new PantallaPrincipal();
            menu.setVisible(true);
            dispose();
            contador = 0;
        }
    }
}
