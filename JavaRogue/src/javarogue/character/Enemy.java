package javarogue.character;

public abstract class Enemy extends Character{
	
	private int radius;
	private boolean presence;
	private boolean armed;
	
	public Enemy(int x,int y,int life,int attach,int shield, int radius, boolean presence, boolean armed) {
		super(x,y,life,attach,shield);
		setRadius(radius);
		setPresence(presence);
		this.armed=armed;
	}
	
	public void takeObject() {
		//implementare come raccogliere oggetti
	}
	
	public void researchObject() {
		if(this.getArmed()==true)
			return;
		else
		{
			
		}
		//implementare la ricerca di oggetti
	}
	
	//getter
	public int getRadius() {
		return this.radius;
	}
	public boolean getPresence() {
		return this.presence;
	}
	public boolean getArmed() {
		return this.armed;
	}

	
	//setter
	public void setRadius(int radius) {
		this.radius=radius;
		return;
	}
	public void setPresence(boolean presence) {
		this.presence=presence;
	}
	public void setArmed() {
		if(this.getAttachModifier()>0)
			this.armed=true;
		else
			this.armed=false;
		return;
	}

}
