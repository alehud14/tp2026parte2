package juego;

import java.awt.Image;
import entorno.Herramientas;

public class Fondo {
	private double posicionX;
	private double posicionY;
	
	private Image imagen;
	
	Fondo(double x, double y, String rutaImagen){
		this.posicionX = x;
		this.posicionY = y;
		
		this.imagen = Herramientas.cargarImagen("multimedia/imagenes/fondos/Fondo1.png");
	}
	
	public void dibujarFondo(entorno.Entorno entorno) {
		entorno.dibujarImagen(this.imagen, this.posicionX, this.posicionY, 0, 4);
	}
	
	public void avanzarCamara(double velocidad) {
		this.posicionX = this.posicionX - velocidad;
	}
	
}
	