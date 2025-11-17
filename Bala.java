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
public class Bala {
    public int x, y, ancho, alto;
    public int dy;

    public Bala(int x, int y, int ancho, int alto, int dy) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.dy = dy;
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x, y, ancho, alto);
    }

    public void dibujar(Graphics2D g2) {
        g2.setColor(Color.YELLOW);
        g2.fillRect(x, y, ancho, alto);
    }
}
