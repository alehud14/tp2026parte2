package juego;

import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class Plataforma {
	private double posicionX;
	private double posicionY;
	private double ancho;
	private double alto;
	private Image imagen;
	
	public Plataforma(double x, double y, double ancho, double alto, String Image) {
        this.posicionX = x;
        this.posicionY = y;
        this.ancho = ancho;
        this.alto = alto;
        this.imagen = Herramientas.cargarImagen(Image);
	}
	
	public void avanzarCamara(double velocidad) {
        this.posicionX = this.posicionX - velocidad;
    }
	
	public void dibujar(Entorno entorno) {
        entorno.dibujarImagen(this.imagen, this.posicionX, this.posicionY, 0, 4);
    }
	
	public double getX() { 
		return this.posicionX; 
		}
	
    public double getY() { 
    	return this.posicionY; 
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
