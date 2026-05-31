package juego;

import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class Enemigo {

    private double posicionX;
    private double posicionY;
    private double ancho;
    private double alto;
    private double velocidad;
    private Image imagen;
    private boolean dirigiendoDerecha;

    public Enemigo(double x, double y, boolean dirigiendoDerecha) {
        this.posicionX = x;
        this.posicionY = y;
        this.ancho = 64;
        this.alto = 64;
        this.velocidad = 3;
        this.dirigiendoDerecha = dirigiendoDerecha;

        if (Math.random() < 0.5) {
            this.imagen = Herramientas.cargarImagen("multimedia/imagenes/enemigos/Medusa.png");
        } else {
            this.imagen = Herramientas.cargarImagen("multimedia/imagenes/enemigos/PezDiablo.png");
        }
    }

    public void mover() {
        if (this.dirigiendoDerecha) {
            this.posicionX += this.velocidad;
        } else {
            this.posicionX -= this.velocidad;
        }
    }

    public boolean salioDePantalla() {
        return this.posicionX > 1920 + 100 || this.posicionX < -100;
    }

    public boolean colisionaCon(Personaje p) {
        boolean superponeX = this.getBordeDerecho() >= p.getBordeIzquierdo()
                          && this.getBordeIzquierdo() <= p.getBordeDerecho();
        boolean superponeY = this.getBordeInferior() >= p.getBordeSuperior()
                          && this.getBordeSuperior() <= p.getBordeInferior();
        return superponeX && superponeY;
    }

    public void dibujar(Entorno entorno) {
        entorno.dibujarImagen(this.imagen, this.posicionX, this.posicionY, 0, 4);
    }

    public void avanzarCamara(double velocidad) {
        this.posicionX -= velocidad;
    }

    public double getBordeIzquierdo() { return this.posicionX - (this.ancho / 2); }
    public double getBordeDerecho()   { return this.posicionX + (this.ancho / 2); }
    public double getBordeSuperior()  { return this.posicionY - (this.alto / 2); }
    public double getBordeInferior()  { return this.posicionY + (this.alto / 2); }
    public double getPosicionX()      { return this.posicionX; }
    public double getPosicionY()      { return this.posicionY; }
}