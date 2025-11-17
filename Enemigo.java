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
public class Enemigo {
    public int x, y, ancho, alto;
    public int velocidad;

    public Enemigo(int x, int y, int ancho, int alto, int velocidad) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.velocidad = velocidad;
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x, y, ancho, alto);
    }

    public void dibujar(Graphics2D g2) {
        g2.setColor(Color.RED);
        g2.fillRect(x, y, ancho, alto);
    }
}
