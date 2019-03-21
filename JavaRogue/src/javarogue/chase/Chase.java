import java.util.Random;

public class Chase{
	
	private Enemy enemy;
	
	private double distX;
	private double distY;
	
	private int characterX;
	private int characterY;	
	
	public Chase(Enemy enemy,int characterX, int characterY) {
		
		this.enemy = enemy;
		this.characterX=characterX;
		this.characterY=characterY;
		
		this.distX=enemy.getPosX()-this.characterX;
		this.distY=enemy.getPosY()-this.characterY;
		
	}
	
	public void findCharacter() {
		
		//use of the Pythagorean theorem to check if the character is inside the enemy's activation circle
		final double hypotenuse = Math.sqrt(Math.pow(distX,2)+Math.pow(distY,2));
		
		if(hypotenuse<enemy.getRadius()) {
			enemy.setActivation(true);
		}
		else {
			enemy.setActivation(false);
		}
		return;
	}
	
	public void moveX() {
		if(enemy.getActivation()==true) {
			if(distX<0)
				enemy.setPosX(enemy.getPosX()+1);
			else
				enemy.setPosX(enemy.getPosX()-1);
			return;
		}
		else
			return;
		
	}
	
	public void moveY() {
		if(enemy.getActivation()==true) {
			if(distY<0)
				enemy.setPosY(enemy.getPosY()+1);
			else
				enemy.setPosY(enemy.getPosY()-1);
			return;
		}
		else
			return;
	}
	
	public void moveToCharacter() {
		if(Math.abs(this.distX)>Math.abs(this.distY))
			this.moveX();
		else if(Math.abs(this.distX)<Math.abs(this.distY))
			this.moveY();
		else {
			if(this.distX!=0 & this.distY!=0) {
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
