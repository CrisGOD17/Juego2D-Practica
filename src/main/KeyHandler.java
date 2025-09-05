package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

	public boolean upPressed, downPressed, leftPressed, rightPressed;

	
	
	@Override
	public void keyTyped(KeyEvent e) {
		//Este metodo no se va a usar aun
	}

	@Override
	public void keyPressed(KeyEvent e) {

		int code = e.getKeyCode();

		if (code == KeyEvent.VK_W) {
			upPressed = true;  // tecla W Presionada
		}
		if (code == KeyEvent.VK_S) {
			downPressed = true;  // tecla S Presionada
		}
		if (code == KeyEvent.VK_A) {
			leftPressed = true; // tecla A Presionada
		}
		if (code == KeyEvent.VK_D) {
			rightPressed = true; // tecla D Presionada
		}

	}

	@Override
	public void keyReleased(KeyEvent e) {
		int code = e.getKeyCode();

		if (code == KeyEvent.VK_W) {
			upPressed = false; // tecla W soltada
		}
		if (code == KeyEvent.VK_S) {
			downPressed = false; // tecla S soltada
		}
		if (code == KeyEvent.VK_A) {
			leftPressed = false; // tecla A soltada
		}
		if (code == KeyEvent.VK_D) {
			rightPressed = false; // tecla D soltada
		}

	}

	
//	
//	public void keyPressed(KeyEvent e) {
//
//		int code = e.getKeyCode();
//
//		if (code == KeyEvent.VK_UP) {
//			upPressed = true;  // tecla W Presionada
//		}
//		if (code == KeyEvent.VK_DOWN) {
//			downPressed = true;  // tecla S Presionada
//		}
//		if (code == KeyEvent.VK_LEFT) {
//			leftPressed = true; // tecla A Presionada
//		}
//		if (code == KeyEvent.VK_RIGHT) {
//			rightPressed = true; // tecla D Presionada
//		}
//
//	}
//
//	@Override
//	public void keyReleased(KeyEvent e) {
//		int code = e.getKeyCode();
//
//		if (code == KeyEvent.VK_UP) {
//			upPressed = false; // tecla W soltada
//		}
//		if (code == KeyEvent.VK_DOWN) {
//			downPressed = false; // tecla S soltada
//		}
//		if (code == KeyEvent.VK_LEFT) {
//			leftPressed = false; // tecla A soltada
//		}
//		if (code == KeyEvent.VK_RIGHT) {
//			rightPressed = false; // tecla D soltada
//		}
//
//	}
	
	
	
	
	
	
	
	
	
	
	
}
