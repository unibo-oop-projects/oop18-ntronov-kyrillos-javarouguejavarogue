
public class Enemy extends Character{
	
	private int radius;
	private boolean activation;
	
	public Enemy(int x,int y,int life,int attach,int shield, int radius, boolean activation) {
		super(x,y,life,attach,shield);
		setRadius(radius);
		setActivation(activation);
	}
	
	public void movement() {
		//implementare calcolo percorso migliore verso oggetti e personaggio
	}
	
	public void takeObject() {
		//implementare come raccogliere oggetti
	}
	
	//getter
	public int getRadius() {
		return this.radius;
	}
	public boolean getActivation() {
		return this.activation;
	}
	
	//setter
	public void setRadius(int radius) {
		this.radius=radius;
		return;
	}
	public void setActivation(boolean activation) {
		this.activation=activation;
	}
}
