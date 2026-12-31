package Juego;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Top5 extends JFrame {

    private JLabel titulo;
    private JLabel top1, top2, top3, top4, top5;
    private JLabel jugador1, jugador2, jugador3, jugador4, jugador5;
    private JLabel movJugador1, movJugador2, movJugador3, movJugador4, movJugador5;
    private JPanel panel;
    private JButton regresar;

    int nMovimientos=0;
    String nNombres = "";
    boolean ordenar = true;

    public Top5(){

        this.setSize(325,310);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("Torres de Hanoi");
        this.setVisible(true);

        panel();
        etiquetas();
        regresar();



        while (ordenar){
            ordenar = false;
            for (int i = 0; i < GuardarJugador.movements.size()-1; i++) {

                if (GuardarJugador.movements.get(i) > GuardarJugador.movements.get(i+1)) {
                    nMovimientos = GuardarJugador.movements.get(i+1);
                    GuardarJugador.movements.set(i+1,GuardarJugador.movements.get(i));
                    GuardarJugador.movements.set(i,nMovimientos);

                    nNombres = GuardarJugador.names.get(i+1);
                    GuardarJugador.names.set(i+1,GuardarJugador.names.get(i));
                    GuardarJugador.names.set(i,nNombres);

                    ordenar = true;
                }
            }
        }
        topJugadores();
    }

    public void panel(){
        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.getContentPane().add(panel);
        this.panel.setBackground(Color.WHITE);
    }

    public void regresar(){

        ImageIcon regresar = new ImageIcon("src/Imagenes/Regresar.png");
        this.regresar = new JButton();
        this.regresar.setIcon(new ImageIcon(regresar.getImage().getScaledInstance(83,12,Image.SCALE_SMOOTH)));
        this.regresar.setBounds(223,255,83,12);
        this.regresar.setBackground(Color.white);
        this.regresar.setBorder(null);
        this.regresar.addActionListener(this::ActionPerformed);
        panel.add(this.regresar);

    }

    public void etiquetas(){

        ImageIcon titulo = new ImageIcon("src/Imagenes/Top5.png");
        this.titulo = new JLabel(titulo);
        this.titulo.setBounds(90, 0, titulo.getIconWidth(), titulo.getIconHeight());
        panel.add(this.titulo);

        ImageIcon top1 = new ImageIcon("src/Imagenes/1.png");
        this.top1 = new JLabel(top1);
        this.top1.setBounds(0, 40, top1.getIconWidth(), top1.getIconHeight());
        panel.add(this.top1);

        ImageIcon top2 = new ImageIcon("src/Imagenes/2.png");
        this.top2 = new JLabel(top2);
        this.top2.setBounds(0, 80, top2.getIconWidth(), top2.getIconHeight());
        panel.add(this.top2);

        ImageIcon top3 = new ImageIcon("src/Imagenes/3.png");
        this.top3 = new JLabel(top3);
        this.top3.setBounds(0, 120, top3.getIconWidth(), top3.getIconHeight());
        panel.add(this.top3);

        ImageIcon top4 = new ImageIcon("src/Imagenes/4.png");
        this.top4 = new JLabel(top4);
        this.top4.setBounds(0, 160, top4.getIconWidth(), top4.getIconHeight());
        panel.add(this.top4);

        ImageIcon top5 = new ImageIcon("src/Imagenes/5.png");
        this.top5 = new JLabel(top5);
        this.top5.setBounds(0, 200, top5.getIconWidth(), top5.getIconHeight());
        panel.add(this.top5);
    }

    public void topJugadores(){

        switch (GuardarJugador.names.size()){

            case 1:{
                top1();
                break;
            }
            case 2:{
                top1();
                top2();
                break;
            }
            case 3:{
                top1();
                top2();
                top3();
                break;
            }
            case 4:{
                top1();
                top2();
                top3();
                top4();
                break;
            }
            case 5:{
                top1();
                top2();
                top3();
                top4();
                top5();
                break;
            }
        }
    }

    public void top1(){

        this.jugador1 = new JLabel();
        this.jugador1.setText(GuardarJugador.names.get(0));
        this.jugador1.setFont(new Font("Agency FB",Font.BOLD,20));
        this.jugador1.setBounds(45,55,100,24);
        this.jugador1.setBackground(Color.white);
        this.panel.add(this.jugador1);

        this.movJugador1 = new JLabel();
        this.movJugador1.setText(Integer.toString(GuardarJugador.movements.get(0)+1));
        this.movJugador1.setFont(new Font("Agency FB",Font.BOLD,20));
        this.movJugador1.setBounds(280,55,100,24);
        this.movJugador1.setBackground(Color.white);
        this.panel.add(this.movJugador1);

    }

    public void top2(){

        this.jugador2 = new JLabel();
        this.jugador2.setText(GuardarJugador.names.get(1));
        this.jugador2.setFont(new Font("Agency FB",Font.BOLD,20));
        this.jugador2.setBounds(45,95,100,24);
        this.jugador2.setBackground(Color.white);
        this.panel.add(this.jugador2);

        this.movJugador2 = new JLabel();
        this.movJugador2.setText(Integer.toString(GuardarJugador.movements.get(1)+1));
        this.movJugador2.setFont(new Font("Agency FB",Font.BOLD,20));
        this.movJugador2.setBounds(280,95,100,24);
        this.movJugador2.setBackground(Color.white);
        this.panel.add(this.movJugador2);

    }

    public void top3(){

        this.jugador3 = new JLabel();
        this.jugador3.setText(GuardarJugador.names.get(2));
        this.jugador3.setFont(new Font("Agency FB",Font.BOLD,20));
        this.jugador3.setBounds(45,135,100,24);
        this.jugador3.setBackground(Color.white);
        this.panel.add(this.jugador3);

        this.movJugador3 = new JLabel();
        this.movJugador3.setText(Integer.toString(GuardarJugador.movements.get(2)+1));
        this.movJugador3.setFont(new Font("Agency FB",Font.BOLD,20));
        this.movJugador3.setBounds(280,135,100,24);
        this.movJugador3.setBackground(Color.white);
        this.panel.add(this.movJugador3);

    }

    public void top4(){

        this.jugador4 = new JLabel();
        this.jugador4.setText(GuardarJugador.names.get(3));
        this.jugador4.setFont(new Font("Agency FB",Font.BOLD,20));
        this.jugador4.setBounds(45,175,100,24);
        this.jugador4.setBackground(Color.white);
        this.panel.add(this.jugador4);

        this.movJugador4 = new JLabel();
        this.movJugador4.setText(Integer.toString(GuardarJugador.movements.get(3)+1));
        this.movJugador4.setFont(new Font("Agency FB",Font.BOLD,20));
        this.movJugador4.setBounds(280,55,100,24);
        this.movJugador4.setBackground(Color.white);
        this.panel.add(this.movJugador4);

    }

    public void top5(){

        this.jugador5 = new JLabel();
        this.jugador5.setText(GuardarJugador.names.get(4));
        this.jugador5.setFont(new Font("Agency FB",Font.BOLD,20));
        this.jugador5.setBounds(45,215,100,24);
        this.jugador5.setBackground(Color.white);
        this.panel.add(this.jugador5);

        this.movJugador5 = new JLabel();
        this.movJugador5.setText(Integer.toString(GuardarJugador.movements.get(4)+1));
        this.movJugador5.setFont(new Font("Agency FB",Font.BOLD,20));
        this.movJugador5.setBounds(280,55,100,24);
        this.movJugador5.setBackground(Color.white);
        this.panel.add(this.movJugador5);

    }

    private void ActionPerformed(ActionEvent e) {

        if(e.getSource() == this.regresar){

            dispose();

        }
    }
}
