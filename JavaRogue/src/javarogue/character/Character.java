package javarogue.character;

public abstract class Character {
	private int posX;
	private int posY;
	
	private int life;
	private int attach;
	private int shield;
	
	private int lifeModifier;
	private int attachModifier;
	private int shieldModifier;
		
	public Character(int x,int y,int life,int attach,int shield) {
		setPosX(x);
		setPosY(y);
		setLife(life);
		setAttach(attach);
		setShield(shield);
		this.lifeModifier=0;
		this.attachModifier=0;
		this.shieldModifier=0;
	}
	
	//getter
	public int getPosX() {
		return this.posX;
	}
	public int getPosY() {
		return this.posY;
	}
	public int getLife() {
		return this.life;
	}
	public int getAttach() {
		return this.attach;
	}
	public int getShield() {
		return this.shield;
	}
	public int getLifeModifier() {
		return this.lifeModifier;
	}
	public int getAttachModifier() {
		return this.attachModifier;
	}
	public int getShieldModifier() {
		return this.shieldModifier;
	}
	
	//setter
	public void setPosX(int x) {
		this.posX=x;
		return;
	}
	public void setPosY(int y) {
		this.posY=y;
		return;
	}
	public void setLife(int life) {
		this.life=life+this.lifeModifier;
		return;
	}
	public void setAttach(int attach) {
		this.attach=attach+this.attachModifier;
		return;
	}
	public void setShield(int shield) {
		this.shield=shield+this.shieldModifier;
		return;
	}
	public void setLifeModifier(int lifeModifier) {
		this.lifeModifier=lifeModifier;
		setLife(this.life);
		return;
	}
	public void setAttachModifier(int attachModifier) {
		this.attachModifier=attachModifier;
		setAttach(this.attach);
		return;
	}
	public void setShieldModifier(int shieldModifier) {
		this.shieldModifier=shieldModifier;
		setShield(this.shield);
		return;
	}
	
	public abstract void movement();
	public abstract void takeObject();
}
