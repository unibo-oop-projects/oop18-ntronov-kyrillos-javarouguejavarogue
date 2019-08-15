package javarogue.character;

public interface GenericEnemy {

	public void researchObject();
	
	public int getRadius();
	public boolean getPresence();
	public boolean getArmed();
	
	public void setRadius(int radius);
	public void setPresence(boolean presence);
	public void setArmed(boolean armed);
	
	public void moveTo(int x, int y);
}
