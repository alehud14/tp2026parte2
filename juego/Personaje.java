package juego;

import java.awt.Image;
import entorno.Herramientas;

public class Personaje {
	// Estado
	private int vida;
	private double posicionX;
	private double posicionY;
	private double velocidad;
	
	// Gravedad
	private double velocidadY;
	private double gravedad;
	private double fuerzaSalto;
    private boolean apoyadoEnSuelo;
	
	// Hitbox
	private double alto;
	private double ancho;
	
	// Sprite
	private Image spriteDerecha;
	private Image spriteIzquierda;
	private Image spriteActual;
	
	Personaje(int vida, double posicionX, double posicionY, double velocidad){
		this.vida = vida;
		this.posicionX = posicionX;
		this.posicionY = posicionY;
		this.velocidad = velocidad;
		
		this.velocidadY = 0;
		this.gravedad = 0.5;
		this.fuerzaSalto = 18;
        this.apoyadoEnSuelo = false;
		
		this.alto = 30 * 6;
		this.ancho = 24 * 6;
				
		this.spriteDerecha = Herramientas.cargarImagen("multimedia/imagenes/PrincesaDer.png");
		this.spriteIzquierda = Herramientas.cargarImagen("multimedia/imagenes/PrincesaIzq.png");
		
		this.spriteActual = this.spriteDerecha;
		
	}	
		
	public void dibujar(entorno.Entorno entorno) {
		entorno.dibujarImagen(this.spriteActual, this.posicionX, this.posicionY, 0, 6);
	}
	
	// Movimiento
	public void moverDerecha() {
		this.posicionX = this.posicionX + this.velocidad;
		this.spriteActual = this.spriteDerecha;		
	}
	
	public void moverIzquierda() {
		this.posicionX = this.posicionX - this.velocidad;
		this.spriteActual = this.spriteIzquierda;
	}
	
	public void saltar() {
        if (this.apoyadoEnSuelo == true) {
            this.velocidadY = -this.fuerzaSalto; 
            this.apoyadoEnSuelo = false;         
        }
    }
	
	// Vidas
	public void ganarVida() {
        if (this.vida < 12) {
            this.vida++;
            System.out.println("Vidas actuales: " + this.vida);
        } 
        else {
            System.out.println("¡Salud al máximo!");
        }
    }
	
	public void perderVida() {
		this.vida--;
	}
	
	// Gravedad
	public void aplicarGravedad() {
        this.velocidadY = this.velocidadY + this.gravedad; 
        this.posicionY = this.posicionY + this.velocidadY; 
    }
	
	public void setApoyadoEnSuelo(boolean estado) {
        this.apoyadoEnSuelo = estado;
    }
	
	// Hitbox
	public boolean hayColision(Personaje p, Plataforma plat) {
	    if (plat == null) {
	        return false;
	    }
	    boolean superponeX = p.getBordeDerecho() >= plat.getBordeIzquierdo() && p.getBordeIzquierdo() <= plat.getBordeDerecho();                      
	    boolean superponeY = p.getBordeInferior() >= plat.getBordeSuperior() && p.getBordeSuperior() <= plat.getBordeInferior();
	    return superponeX && superponeY;
	}
	
	
	// Getters y setters
	
	public int getVida() {
		return this.vida;
	}
	
	public double getVelocidad() {
		return this.velocidad;	
	}
	
	public double getVelocidadY() {
		return this.velocidadY;	
	}

	public double getPosicionX() {
		return this.posicionX;
	}
	
	public double getPosicionY() {
		return this.posicionY;
	}
	
	public double getAlto() { 
		return this.alto; 
	}
	
	public double getAncho() {
		return this.ancho;
	}
	
	public void setX(double nuevaX) {
		this.posicionX = nuevaX;
	}

	public void setY(double nuevaY) { 
		this.posicionY = nuevaY;
	}
	
	public void setVelocidadY(double nuevaVel) {
		this.velocidadY = nuevaVel; 
	}

	public double getBordeIzquierdo() { 
		return this.posicionX - (this.ancho / 2); 
	}
	
	public double getBordeDerecho() { 
		return this.posicionX + (this.ancho / 2); 
	}
	
	public double getBordeSuperior() { 
		return this.posicionY - (this.alto / 2);
	}
	
	public double getBordeInferior() { 
		return this.posicionY + (this.alto / 2);
	}
}