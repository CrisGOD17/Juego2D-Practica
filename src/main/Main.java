package main;

import javax.swing.JFrame;

public class Main {

	   public static void main(String[]args){
		    
		    JFrame window = new JFrame("Juego 2D"); // titulo en ventana
		    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // accion de cerrar del juego
		    window.setResizable(false); // la ventana del juego no puede aumentar de tamaño ni disminuir
		   
		    GamePanel gamePanel = new GamePanel(); // instanciamos el game panel
		    window.add(gamePanel); // añadimos el gamepanel a la ventana
		    window.pack(); // esto hace que esta ventana sea del tamaño determinado por el gamepanel
		    
		    
		    
		    window.setLocationRelativeTo(null);  // esto hace que el juego inicie centrado en la pantalla del usuario
		    window.setVisible(true);  // pone visible la pantalla
		  
		  
		    gamePanel.setupGame();
		    gamePanel.startGameThread();
		    
		    
		    }
}
