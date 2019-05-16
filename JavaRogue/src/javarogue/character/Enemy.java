package javarogue.character;

import java.util.Random;

import javarogue.objects.GameObject;
import javarogue.objects.ObjectState;
import javarogue.tileengine.Tile;
import javarogue.utility.Position;

public abstract class Enemy extends Character implements GenericEnemy{
	
	private GameObject object;
	private int radius;
	private boolean presence;
	private boolean armed;
	
	public Enemy(int x,int y,int life,int attach,int shield, int radius, boolean presence, boolean armed) {
		super(x,y,life,attach,shield);
		setRadius(radius);
		setPresence(presence);
		setArmed(true);
	}
	
	public void researchObject() {
		int radius=1;
		if(this.getArmed()==true)
			return;
		else
		{
			boolean check=false;
			while(check==false) {
				for(int i=-radius;i<radius;i++) {
					for(int j=-radius;j<radius;j++) {
						Position pos =new Position(i,j);
						if(pos.equals(object.GetPosition())) {
							if(object.GetState()==ObjectState.EQUIPPABLE) {
								check=true;
								this.moveTo(i, j);
							}
						}
					}
				}
				radius++;
				if(radius>5) {
					randomMovement();
				}
				this.researchObject();
			}
		}
	}
	
	public void randomMovement() {
		Random random = new Random();
		int rand = random.nextInt();
		if(rand%4==0) {
			Position position = new Position(this.getPosX()+1,this.getPosY());
			if(walkable(position)==true)
				this.setPosX(this.getPosX()+1);
			else
				randomMovement();
		}else if(rand%4==1){
			Position position = new Position(this.getPosX(),this.getPosY()+1);
			if(walkable(position)==true)
				this.setPosY(this.getPosY()+1);
			else
				randomMovement();
		}else if(rand%4==2) {
			Position position = new Position(this.getPosX()-1,this.getPosY());
			if(walkable(position)==true)
				this.setPosX(this.getPosX()-1);
			else
				randomMovement();
		}else {
			Position position = new Position(this.getPosX(),this.getPosY()-1);
			if(walkable(position)==true)
				this.setPosY(this.getPosY()-1);
			else
				randomMovement();
		}
	}
	
	boolean walkable(Position position) {
		if(position.equals(Tile.FLOOR))
			return true;
		else
			return false;
	}
	
	//getter
	public int getRadius() {
		return this.radius;
	}
	public boolean getPresence() {
		return this.presence;
	}
	public boolean getArmed() {
		if(this.getAttachModifier()>0)
			this.armed=true;
		else
			this.armed=false;
		return(this.armed);
	}

	
	//setter
	public void setRadius(int radius) {
		this.radius=radius;
		return;
	}
	public void setPresence(boolean presence) {
		this.presence=presence;
		return;
	}
	public void setArmed(boolean armed) {
		this.armed=armed;
		return;
	}
	
	public void moveTo(int x, int y) {
		//move the enemy in a particular place
		while(distX(x)!=0 && distY(y)!=0) {
			//if not arrived
			if(distX(x)<distY(y)) {
				this.setPosY(this.getPosY()+1);
			}
			else if(distX(x)>distY(y)) {
				this.setPosX(this.getPosX()+1);
			}else {
				Random random = new Random();
				int rand = random.nextInt();
				if(rand%2==0) {
					this.setPosX(this.getPosX()+1);
				}else {
					this.setPosY(this.getPosY()+1);
				}
			}
		}
	}
	
	public int distX(int x) {
		return(Math.abs(this.getPosX()-x));
	}
	public int distY(int y) {
		return(Math.abs(this.getPosY()-y));
	}
	
	public void print() {
		System.out.println("X: "+this.getPosX()+" Y: "+this.getPosY());
		System.out.println("Life: "+this.getLife()+" Attach: "+this.getAttach()+" Defense: "+this.getShield());
		System.out.println("Raggio di ricerca: "+this.getRadius());
		if(this.getArmed()==true) {
			System.out.println("Il nemico è armato");
		}
		else
		{
			System.out.println("Il nemico non è ancora armato");
		}
		return;
	}
}

