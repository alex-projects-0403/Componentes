/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.componentes;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

/**
 *
 * @author Alejandro
 */
public class PantallaJuego extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PantallaJuego.class.getName());
    
    // Variables del juego
    private int jugadorX = 380;
    private final int jugadorY = 500;
    private final int jugadorAncho = 40;
    private final int jugadorAlto = 40;
    private int velocidadJugador = 6;

    private boolean izquierda = false;
    private boolean derecha = false;
    private boolean disparar = false;

    private final ArrayList<Rectangle> listaEnemigos = new ArrayList<>();
    private final ArrayList<Rectangle> listaBalas = new ArrayList<>();

    private Timer temporizadorJuego;
    private Timer temporizadorEnemigos;

    private int puntuacion = 0;
    /**
     * Creates new form PantallaJuego
     */
    public PantallaJuego() {
        initComponents();
        configurarVentana();
        configurarJuego();
        configurarControles();
    }
    
    private void configurarVentana() {
        setTitle("Juego");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
     private void configurarJuego() {
        PanelJuego = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dibujarJuego(g);
            }
        };

        PanelJuego.setBackground(Color.BLACK);
        PanelJuego.setFocusable(true);
        setContentPane(PanelJuego);
        
        // Temporizador principal
        temporizadorJuego = new Timer(16, e -> actualizar());
        temporizadorJuego.start();
        
        // Temporizador para generar enemigos
        temporizadorEnemigos = new Timer(1000, e -> crearEnemigo());
        temporizadorEnemigos.start();
    }
     
    private void configurarControles() {
        PanelJuego.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT -> izquierda = true;
                    case KeyEvent.VK_RIGHT -> derecha = true;
                    case KeyEvent.VK_SPACE -> disparar = true;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT -> izquierda = false;
                    case KeyEvent.VK_RIGHT -> derecha = false;
                    case KeyEvent.VK_SPACE -> disparar = false;
                }
            }
        });
    }
    
    private void crearEnemigo() {
        int x = (int) (Math.random() * (PanelJuego.getWidth() - 40));
        listaEnemigos.add(new Rectangle(x, -40, 40, 40));
    }

    private void crearBala() {
        listaBalas.add(new Rectangle(jugadorX + 18, jugadorY - 20, 5, 10));
    }
    
    private void actualizar() {

        // Movimiento del jugador
        if (izquierda) jugadorX -= velocidadJugador;
        if (derecha) jugadorX += velocidadJugador;

        if (jugadorX < 0) jugadorX = 0;
        if (jugadorX + jugadorAncho > PanelJuego.getWidth())
            jugadorX = PanelJuego.getWidth() - jugadorAncho;

        // Disparo continuo si mantienes la barra espaciadora
        if (disparar && Math.random() < 0.15) {
            crearBala();
        }

        // Mover balas y eliminarlas
        listaBalas.removeIf(bala -> {
            bala.y -= 10;
            return bala.y < -20;
        });

        // Mover enemigos y detectar colisiones
        listaEnemigos.removeIf(enemigo -> {

            enemigo.y += 4;

            // Colision con jugador
            Rectangle jugadorRect = new Rectangle(jugadorX, jugadorY, jugadorAncho, jugadorAlto);
            if (enemigo.intersects(jugadorRect)) {
                finDelJuego();
            }

            // Colision bala-enemigo
            for (Rectangle bala : listaBalas) {
                if (enemigo.intersects(bala)) {
                    puntuacion += 10;
                    listaBalas.remove(bala);
                    return true;
                }
            }

            return enemigo.y > PanelJuego.getHeight();
        });

        PanelJuego.repaint();
    }
    
    private void dibujarJuego(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        // Dibujar jugador
        g2.setColor(Color.CYAN);
        g2.fillRect(jugadorX, jugadorY, jugadorAncho, jugadorAlto);

        // Dibujar enemigos
        g2.setColor(Color.RED);
        for (Rectangle enemigo : listaEnemigos) {
            g2.fill(enemigo);
        }

        // Dibujar balas
        g2.setColor(Color.YELLOW);
        for (Rectangle bala : listaBalas) {
            g2.fill(bala);
        }

        // Dibujar puntuación
        g2.setColor(Color.WHITE);
        g2.drawString("Puntos: " + puntuacion, 10, 20);
    }
    
    private void finDelJuego() {
        temporizadorJuego.stop();
        temporizadorEnemigos.stop();
        JOptionPane.showMessageDialog(this, "Fin del juego.\nPuntuación: " + puntuacion);
        System.exit(0);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelJuego = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout PanelJuegoLayout = new javax.swing.GroupLayout(PanelJuego);
        PanelJuego.setLayout(PanelJuegoLayout);
        PanelJuegoLayout.setHorizontalGroup(
            PanelJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        PanelJuegoLayout.setVerticalGroup(
            PanelJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelJuego, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelJuego, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new PantallaJuego().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelJuego;
    // End of variables declaration//GEN-END:variables
}
