package Juego;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class GuardarJugador extends JFrame {

    private JPanel panel;
    private JLabel felicidades;
    private JLabel etiNombre;
    private JLabel etiMovimientos;
    private JLabel movimientos;
    private JTextField ingresarNombre;
    private JButton guardar;

    static String nombre;
    static String movi;
    static int noMovimientos;

    static ArrayList<String> names = new ArrayList<String>();
    static ArrayList<Integer> movements = new ArrayList<Integer>();

    public GuardarJugador(){
        this.setSize(325,250);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("Torres de Hanoi");
        this.setVisible(true);

        panel();
        etiquetas();
        textField();
        guardar();

    }

    public void panel(){

        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.getContentPane().add(panel);
        this.panel.setBackground(Color.WHITE);

    }

    public void etiquetas(){

        ImageIcon congratulation = new ImageIcon("src/Imagenes/Felicidades.png");
        this.felicidades = new JLabel(congratulation);
        this.felicidades.setBounds(5, 0, congratulation.getIconWidth(), congratulation.getIconHeight());
        panel.add(this.felicidades);

        ImageIcon nombre = new ImageIcon("src/Imagenes/Nombre.png");
        this.etiNombre = new JLabel(nombre);
        this.etiNombre.setBounds(0, 80, nombre.getIconWidth(), nombre.getIconHeight());
        panel.add(this.etiNombre);

        ImageIcon movimientos = new ImageIcon("src/Imagenes/Movimientos.png");
        this.etiMovimientos = new JLabel(movimientos);
        this.etiMovimientos.setBounds(90, 100, movimientos.getIconWidth(), movimientos.getIconHeight());
        panel.add(this.etiMovimientos);


        movi = String.format("%03d",(Juego.contador+1));
        this.movimientos = new JLabel();
        this.movimientos.setText(movi);
        this.movimientos.setBounds(230,108,50,30);
        panel.add(this.movimientos);

    }

    public void textField(){

        this.ingresarNombre = new JTextField();
        this.ingresarNombre.setBounds(100,95,150,20);
        this.ingresarNombre.setBackground(Color.WHITE);
        this.ingresarNombre.setFont(new Font("Agency FB",Font.BOLD,15));
        this.panel.add(this.ingresarNombre);

    }

    public void guardar(){

        ImageIcon guardar = new ImageIcon("src/Imagenes/Guardar.png");
        this.guardar = new JButton();
        this.guardar.setIcon(new ImageIcon(guardar.getImage().getScaledInstance(113,38,Image.SCALE_SMOOTH)));
        this.guardar.setBounds(95,150,113, 38);
        this.guardar.setBackground(Color.WHITE);
        this.guardar.setBorder(null);
        this.guardar.addActionListener(this::ActionPerformed);
        panel.add(this.guardar);

    }

    private void ActionPerformed(ActionEvent e) {

        if(this.guardar == e.getSource()){

            nombre = this.ingresarNombre.getText();
            noMovimientos = Juego.contador;

            names.add(nombre);
            movements.add(noMovimientos);

            Juego.contador = 0;
            dispose();
        }
    }
}
