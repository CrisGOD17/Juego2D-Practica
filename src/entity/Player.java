package entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity {

	GamePanel gp;
	KeyHandler keyH;

	public final int screenX;
	public final int screenY;
	public int hasKey = 0;
	
	
	public Player(GamePanel gp, KeyHandler keyH) {

		this.gp = gp;
		this.keyH = keyH;
		setDefaultValues();
		getPlayerImage();
		
		solidArea = new Rectangle();
		solidArea.x = 8;
		solidArea.y = 16;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		solidArea.width = 32;
		solidArea.height = 30;
		
		
		
		
		screenX = gp.screenWidth/2 - gp.tileSize/2;
		screenY= gp.screenHeight/2 - gp.tileSize/2;

	}

	public void setDefaultValues() {

		worldX = gp.tileSize * 23;
		worldY = gp.tileSize * 21;
		speed = 4;
		direction = "down";
	}

	public void getPlayerImage() {

		try {
			up1 = ImageIO.read(getClass().getResourceAsStream("/player/player_arriba1.png"));
			up2 = ImageIO.read(getClass().getResourceAsStream("/player/player_arriba2.png"));
			up3 = ImageIO.read(getClass().getResourceAsStream("/player/player_arriba3.png"));
			down1 = ImageIO.read(getClass().getResourceAsStream("/player/player_abajo1.png"));
			down2 = ImageIO.read(getClass().getResourceAsStream("/player/player_abajo2.png"));
			down3 = ImageIO.read(getClass().getResourceAsStream("/player/player_abajo3.png"));
			left1 = ImageIO.read(getClass().getResourceAsStream("/player/player_izquierda1.png"));
			left2 = ImageIO.read(getClass().getResourceAsStream("/player/player_izquierda2.png"));
			right1 = ImageIO.read(getClass().getResourceAsStream("/player/player_derecha1.png"));
			right2 = ImageIO.read(getClass().getResourceAsStream("/player/player_derecha2.png"));

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void update() {
		
		
		if(keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true || keyH.rightPressed == true) {

			if (keyH.upPressed == true) {
				direction = "up";
			}
			if (keyH.downPressed == true) {
				direction = "down";
			}
			if (keyH.leftPressed == true) {
				direction = "left";
			}
			if (keyH.rightPressed == true) {
				direction = "right";
			}

			//checar la colision con las tiles
			collisionOn= false;
			gp.cChecker.checkTile(this);
			
			//checar la colicion de objetos
			int objIndex = gp.cChecker.checkObject(this, true);
			pickUpObject(objIndex);
			
			// si la colicion es falsa el jugador se puede mover
			if(collisionOn == false) {
				switch(direction) {
				
				case "up" : worldY -= speed; break;
					
				case "down" : worldY += speed; break;
					
				case "left" : worldX -= speed; break;
					
				case "right" : worldX += speed; break;
				}
			}
			
			
			
			spriteCounter++;
			if (spriteCounter > 10) {
				if (spriteNum == 1) {
					spriteNum = 2;
				}
				else if (spriteNum == 2) {
					spriteNum = 3;
				}
				else if (spriteNum == 3) {
					spriteNum = 4;
				}
				else if (spriteNum == 4) {
					spriteNum = 5;
				}
				else if (spriteNum == 5) {
					spriteNum = 6;
				}
				else if (spriteNum == 6) {
					spriteNum = 1;
				}
				spriteCounter = 0;
			}
		}


	}
	
	
	public void pickUpObject(int i) {
		if(i != 999) {
			
			String objectName = gp.obj[i].name;
			switch(objectName) {
			case "Key":
				gp.playSE(1);
				hasKey++;
				gp.obj[i]= null;
				gp.ui.showMessage("Conseguiste una llave!!");
				
				
				break;
			case "Door":
				if(hasKey > 0) {
					gp.playSE(3);
					gp.obj[i] = null;
					hasKey--;
					gp.ui.showMessage("Abriste una Puerta!!");
					
				}else {
					gp.ui.showMessage("Necesitas una llave!!");
				}
				break;
				
			case "Boots":
				gp.playSE(2);
				speed+= 2;
				gp.obj[i]= null;
				gp.ui.showMessage("Maxima Velocidad!!");
				break;
				
			case "Chest":
				gp.ui.gameFinished = true;
				gp.stopMusic();
				gp.playSE(4);
				break;
				
			}
			
		}
		
		
	}
	
	
	

	public void draw(Graphics2D g2) {

		BufferedImage image = null;

		switch (direction) {
		case "up":
			if (spriteNum == 1 || spriteNum == 4) {
				image = up1;

			}
			if (spriteNum == 2 || spriteNum == 5) {
				image = up2;
			}
			if (spriteNum == 3 || spriteNum == 6) {
				image = up3;
			}

			break;
		case "down":

			if (spriteNum == 1 || spriteNum == 4) {
				image = down1;
			}
			if (spriteNum == 2 || spriteNum == 5) {
				image = down2;
			}
			if (spriteNum == 3 || spriteNum == 6) {
				image = down3;
			}
			break;
		case "left":

			if (spriteNum == 1 || spriteNum == 3 || spriteNum == 5) {
				image = left1;
			}
			if (spriteNum == 2 || spriteNum == 4 || spriteNum == 6) {
				image = left2;
			}
			break;
		case "right":
			if (spriteNum == 1 || spriteNum == 3 || spriteNum == 5 ) {
				image = right1;
			}
			if (spriteNum == 2 || spriteNum == 4 || spriteNum == 6) {
				image = right2;
			}	
		
			

			break;

		}

		g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);

	}

}
