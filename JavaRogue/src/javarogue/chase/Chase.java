package javarogue.chase;

import java.util.Random;
import javarogue.character.*;

public class Chase{
	
	private int step = 10;
	
	private Enemy enemy;
	private Enemy player;
	
	private double distX;
	private double distY;	
	
	public Chase(Enemy enemy,Enemy player) {
		
		this.enemy = enemy;
		this.player=player;
		
		this.distX=enemy.getPosX()-player.getPosX();
		this.distY=enemy.getPosY()-player.getPosY();
		
	}
		
	public int getDistX() {
		return(enemy.getPosX()-player.getPosX());
	}
	public int getDistY() {
		return(enemy.getPosY()-player.getPosY());
	}
	
	public void findCharacter() {
		
		//use of the Pythagorean theorem to check if the character is inside the enemy's activation circle
		final double hypotenuse = Math.sqrt(Math.pow(distX,2)+Math.pow(distY,2));
		
		if(hypotenuse<enemy.getRadius()) {
//chase character
		}
		else {
//nothing
		}
		return;
	}
	
	public void moveX() {
			if(this.getDistX()<0)
				enemy.setPosX(enemy.getPosX()+step);
			else
				enemy.setPosX(enemy.getPosX()-step);
			return;		
	}
	
	public void moveY() {
			if(this.getDistY()<0)
				enemy.setPosY(enemy.getPosY()+step);
			else
				enemy.setPosY(enemy.getPosY()-step);
			return;
	}
	
	public void moveToCharacter() {
		System.out.println("Dist X: "+this.getDistX()+" Dist Y: "+this.getDistY());
		if(Math.abs(this.getDistX())>Math.abs(this.getDistY()))
			this.moveX();
		else if(Math.abs(this.getDistX())<Math.abs(this.getDistY()))
			this.moveY();
		else {
			if(this.getDistX()!=0 & this.getDistY()!=0) {
				//in the case of equal distances in X and Y, the direction is chosen randomly				
				Random random = new Random();
				int nRand=random.nextInt(1);
				
				switch(nRand) {
				case 0:
					this.moveX();
					break;
				case 1:
					this.moveY();
					break;
				default: break;
				}
			}
		}
	}
}
