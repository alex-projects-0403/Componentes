/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.componentes;

import java.awt.*;

/**
 *
 * @author Alejandro
 */
public class Jugador {
    public int x, y, ancho, alto;
    public int velocidad = 6;

    public Jugador(int x, int y, int ancho, int alto) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
    }

    public void limitarMovimiento(int anchoPanel) {
        if (x < 0) x = 0;
        if (x + ancho > anchoPanel) x = anchoPanel - ancho;
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x, y, ancho, alto);
    }

    public void dibujar(Graphics2D g2) {
        g2.setColor(Color.CYAN);
        g2.fillRect(x, y, ancho, alto);
    }
}
