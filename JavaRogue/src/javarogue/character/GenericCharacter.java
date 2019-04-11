package javarogue.character;

public interface GenericCharacter {

	public int getPosX();
	public int getPosY();
	public int getLife();
	public int getAttach();
	public int getShield();
	public int getLifeModifier();
	public int getAttachModifier();
	public int getShieldModifier();
	
	public void setPosX(int x);
	public void setPosY(int y);
	public void setLife(int life);
	public void setAttach(int attach);
	public void setShield(int shield);
	public void setLifeModifier(int lifeModifier);
	public void setAttachModifier(int attachModifier);
	public void setShieldModifier(int shieldModifier);
}
