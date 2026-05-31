package juego;

import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego
{
	private Entorno entorno;
	
	private Personaje jugador;
	private Fondo[] fondo;
	private Plataforma[] plataformas;
	private Clip musica;
	private FloatControl controlVolumen;
	private Image spriteVida;
	
	private Enemigo[] enemigos;
	private int cantidadMinEnemigos = 3;
	private int timerSpawn = 0;
	
	Juego()
	{
		this.entorno = new Entorno(this, "Proyecto para TP", 1920, 1080);
		
		this.fondo = new Fondo[15];
		for (int i = 0; i < this.fondo.length; i++) {
		    double posX = 960 + (i * 1920); 
		    String rutaImagen;
		    if (i % 2 == 0) {
		        rutaImagen = "multimedia/imagenes/Fondos/fondo1.png";
		    } else {
		        rutaImagen = "multimedia/imagenes/Fondos/fondo2.png";
		    }
		    this.fondo[i] = new Fondo(posX, 540, rutaImagen);
		}
		
		this.jugador = new Personaje(3, 200, 150, 6);
		this.spriteVida = Herramientas.cargarImagen("multimedia/imagenes/Corazon.png");
		
		try {
            this.musica = Herramientas.cargarSonido("multimedia/sonidos/MusicaAgua.wav");
            if (this.musica != null) {
                this.controlVolumen = (FloatControl) this.musica.getControl(FloatControl.Type.MASTER_GAIN);
                this.controlVolumen.setValue(-15.0f); 
                this.musica.loop(Clip.LOOP_CONTINUOUSLY);
            }
        } catch (Exception e) {
            System.out.println("No se pudo cargar el audio");
        }
		
		int plataformasPorLinea = 55; 
		double[] lineasY = {300, 600, 900};
		this.plataformas = new Plataforma[lineasY.length * plataformasPorLinea]; 
		int puntero = 0; 
		for (int i = 0; i < lineasY.length; i++) {
		    double ultimaX = 200; 
		    for (int j = 0; j < plataformasPorLinea; j++) {
		        double anchoActual = 128;
		        String ruta = "multimedia/imagenes/plataforma/PlatCoral.png";
		        if (Math.random() < 0.5) {
		            anchoActual = 256;
		            ruta = "multimedia/imagenes/plataforma/PlatCoral2.png";
		        }
		        this.plataformas[puntero] = new Plataforma(ultimaX, lineasY[i], anchoActual, 64, ruta);
		        ultimaX = ultimaX + anchoActual + (150 + Math.random() * 300);
		        puntero++; 
		    }
		}
		
		this.enemigos = new Enemigo[20];
		
		this.entorno.iniciar();
	}

	public void tick()
	{
		// --- LÓGICA ---
		
		// Gravedad
		this.jugador.aplicarGravedad();
		this.jugador.setApoyadoEnSuelo(false);
		
		// Colisión con plataformas
		for (int i = 0; i < this.plataformas.length; i++) {
            if (this.jugador.hayColision(this.jugador, this.plataformas[i])) {
                Plataforma plat = this.plataformas[i];
                double contactoIzquierdo = this.jugador.getBordeDerecho() - plat.getBordeIzquierdo();
                double contactoDerecho = plat.getBordeDerecho() - this.jugador.getBordeIzquierdo();
                double contactoX = Math.min(contactoIzquierdo, contactoDerecho);
                double contactoArriba = this.jugador.getBordeInferior() - plat.getBordeSuperior();
                double contactoAbajo = plat.getBordeInferior() - this.jugador.getBordeSuperior();
                double contactoY = Math.min(contactoArriba, contactoAbajo);
                if (contactoX < contactoY) {
                    if (contactoIzquierdo < contactoDerecho) {
                        this.jugador.setX(plat.getBordeIzquierdo() - (this.jugador.getAncho() / 2));
                    } else {
                        this.jugador.setX(plat.getBordeDerecho() + (this.jugador.getAncho() / 2));
                    }
                } else {
                    this.jugador.setVelocidadY(0); 
                    if (contactoArriba < contactoAbajo) {
                        this.jugador.setY(plat.getBordeSuperior() - (this.jugador.getAlto() / 2));
                        this.jugador.setApoyadoEnSuelo(true); 
                    } else {
                        this.jugador.setY(plat.getBordeInferior() + (this.jugador.getAlto() / 2));
                    }
                }
            }
        }
		
		// Caída al vacío
		if (this.jugador.getPosicionY() > 1300) {
		    this.jugador.perderVida();
		    this.jugador.setVelocidadY(0); 
		    boolean reaparecido = false;
		    int i = 0;
		    while (i < this.plataformas.length && reaparecido == false) {
		        Plataforma plat = this.plataformas[i];
		        if (plat.getBordeIzquierdo() > 200 && plat.getBordeDerecho() < 1700) {
		            this.jugador.setX(plat.getBordeIzquierdo() + (plat.getBordeDerecho() - plat.getBordeIzquierdo()) / 2);
		            this.jugador.setY(plat.getBordeSuperior() - (this.jugador.getAlto() / 2));
		            reaparecido = true; 
		        }
		        i++;
		    }
		    if (reaparecido == false) {
		        this.jugador.setX(200);
		        this.jugador.setY(150);
		    }
		}
		
		// Teclas y cámara
		if (this.entorno.estaPresionada('d')) {
		    if (this.jugador.getPosicionX() < 1280) {
		        this.jugador.moverDerecha(); 
		    } else {
		        for (int i = 0; i < this.fondo.length; i++) {
		            this.fondo[i].avanzarCamara(this.jugador.getVelocidad());
		        }
		        for (int i = 0; i < this.plataformas.length; i++) {
                    this.plataformas[i].avanzarCamara(this.jugador.getVelocidad());
                }
		        for (int i = 0; i < this.enemigos.length; i++) {
		            if (this.enemigos[i] != null) {
		                this.enemigos[i].avanzarCamara(this.jugador.getVelocidad());
		            }
		        }
		    }
		}
		
		if (this.entorno.estaPresionada('a')) {
            if (this.jugador.getPosicionX() > 50) { 
                this.jugador.moverIzquierda();
            }
        }
		
		if (this.entorno.estaPresionada('w')) {
            this.jugador.saltar();
        }
		
		// Spawn de enemigos
		this.timerSpawn++;
		if (this.timerSpawn >= 90) {
		    this.timerSpawn = 0;
		    int vivos = 0;
		    int slotLibre = -1;
		    for (int i = 0; i < this.enemigos.length; i++) {
		        if (this.enemigos[i] != null) {
		            vivos++;
		        } else if (slotLibre == -1) {
		            slotLibre = i;
		        }
		    }
		    if (vivos < this.cantidadMinEnemigos && slotLibre != -1) {
		        boolean desdeDerecha = Math.random() < 0.5;
		        double spawnX = desdeDerecha ? 1950 : -30;
		        double spawnY = 200 + Math.random() * 600;
		        this.enemigos[slotLibre] = new Enemigo(spawnX, spawnY, !desdeDerecha);
		    }
		}
		
		// Lógica de enemigos (mover y colisionar)
		for (int i = 0; i < this.enemigos.length; i++) {
		    if (this.enemigos[i] != null) {
		        this.enemigos[i].mover();
		        if (this.enemigos[i].salioDePantalla()) {
		            this.enemigos[i] = null;
		        } else if (this.enemigos[i].colisionaCon(this.jugador)) {
		            this.jugador.perderVida();
		            this.enemigos[i] = null;
		        }
		    }
		}

		// --- DIBUJO (siempre al final, de atrás hacia adelante) ---
		
		// 1. Fondo
		for (int i = 0; i < this.fondo.length; i++) {
            this.fondo[i].dibujarFondo(this.entorno); 
        }
		
		// 2. Plataformas
		for (int i = 0; i < this.plataformas.length; i++) {
            this.plataformas[i].dibujar(this.entorno);
        }
		
		// 3. Enemigos
		for (int i = 0; i < this.enemigos.length; i++) {
		    if (this.enemigos[i] != null) {
		        this.enemigos[i].dibujar(this.entorno);
		    }
		}
		
		// 4. Jugador
		this.jugador.dibujar(this.entorno);
		
		// 5. Vidas (HUD)
		for (int i = 0; i < this.jugador.getVida(); i++) {
		    double posX = 50 + (i * 60); 
		    double posY = 50;
		    this.entorno.dibujarImagen(this.spriteVida, posX, posY, 0, 4);
		}
	}
	
	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		Juego juego = new Juego();
	}
}