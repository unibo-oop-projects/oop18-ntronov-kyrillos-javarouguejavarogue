package javarogue.character;

public abstract class Enemy extends Character implements GenericEnemy{
	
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
		if(this.getArmed()==true)
			return;
		else
		{
			//ricerca oggetti in un certo raggio fino a che non trova qualcosa
		}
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
		this.setPosX(x);
		this.setPosY(y);
		return;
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
