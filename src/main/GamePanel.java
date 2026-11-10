package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Player;
import object.SuperObject;
import tile.TileManager;

public class GamePanel extends JPanel implements Runnable {

	// CONFIGURACION DE PANTALLA
	final int originalTileSize = 16; // 16*16 Pixeles
	final int scale = 3; // por cuanto vamos a escalar los assets

	public final int tileSize = originalTileSize * scale; // Aumentar el Tamaño de los pixeles a 48*48
	public final int maxScreenCol = 16; // este es numero maximo de columnas
	public final int maxScreenRow = 12; // y este el numero maximo de filas
	public final int screenWidth = tileSize * maxScreenCol; // ancho de la pantalla del Juego
	public final int screenHeight = tileSize * maxScreenRow; // alto de la pantalla del juego

	
	//CONFIGURACIONES DEL MUNDO
	public final int maxWorldCol = 50;
	public final int maxWorldRow = 50;

	
	
	// FPS
	int FPS = 60;

	// SISTEMA
	TileManager tileM = new TileManager(this); // aqui es donde instanciamos el manejador de Tiles
	KeyHandler keyH = new KeyHandler(); // aqui instanciamos la clase que detectla los imputs del teclado
	Sound music = new Sound();
	Sound se = new Sound();
	public CollisionChecker cChecker = new CollisionChecker(this);
	public AssetSetter aSetter = new AssetSetter(this);
	public UI ui = new UI(this);
	Thread gameThread; // este es el hilo del juego
	
	// ENTIDADES Y OBJETOS
	public Player player = new Player(this, keyH); // estamos instanciando el jugador
	public SuperObject obj[] = new SuperObject[10];

	// POSICION DEFAULT DEL JUGADOR
	int playerX = 100;
	int playerY = 100;
	int playerSpeed = 1;

	public GamePanel() {
		this.setPreferredSize(new Dimension(screenWidth, screenHeight)); //
		this.setBackground(Color.black); // insertar color de fondo a la ventana
		this.setDoubleBuffered(true); // segun el doble buffer mejora el renderizado del juego
		this.addKeyListener(keyH); // Con esto podemos reconocer los inputs del teclado
		this.setFocusable(true); // esto es que la pantalla puede ser enfocada
	}
	
	public void setupGame() {
		aSetter.setObject();
	   
		playMusic(0);
	}

	public void startGameThread() {
		gameThread = new Thread(this);
		gameThread.start();
	}

	@Override
	public void run() {

		
		//esto Es lo que permite que pueda dibujar un fotograma cada segundo 
		double drawInterval = 1000000000 / FPS;
		double delta = 0;
		long lastTime = System.nanoTime();
		long currentTime;

		while (gameThread != null) {

			
			
			currentTime = System.nanoTime();
			delta += (currentTime - lastTime) / drawInterval;
			lastTime = currentTime;

			if (delta >= 1) {
				// COSAS QUE VAMOS A TENER EN ESTE RUN
				// UPDATE:
				update();
				// DRAW:
				repaint();

				delta--;
			}
		}
	}

	// aqui se va a poner toda la informacion que se va a actualizando cada FPS
	public void update() {

		player.update();// aqui hacemos que la informacion del jugador se este actualizando siempre

	}

	// Aqui es donde se dibujan todos los objetos en pantalla
	public void paintComponent(Graphics g) {

		super.paintComponent(g);

		Graphics2D g2 = (Graphics2D) g;
		
		//tiles
		tileM.draw(g2); //aqui es donde llamamos a pintar los tiles
		
		
		//Objectos
		for(int i=0; i < obj.length; i++) {
			if(obj[i] != null) {
				obj[i].draw(g2, this);
			}
		}

		//jugador
		player.draw(g2); // aqui llamamos al metodo dentro de jugador para dibujarlo

		
		// UI 
		ui.draw(g2);
		
		g2.dispose();
	}
	
	public void playMusic(int i) {
		music.setFile(i);
		music.play();
		music.loop();
	}
	
	public void stopMusic() {
		music.stop();
	}
	
	public void playSE(int i) {
		
		se.setFile(i);
		se.play();
		
	}

}
