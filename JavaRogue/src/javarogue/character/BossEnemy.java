package javarogue.character;

public class BossEnemy extends Enemy{

	private int attachModifier;
	
	public BossEnemy(int x, int y, int radius) {
		super(x,y,30,10,10,radius,false,true);
		this.setAttachModifier(attachModifier);
	}

	@Override
	public void movement() {
		if(this.getPresence()==true) {
			if(this.getArmed()==true) {
				randomMovement();
			}
			else {
				researchObject();
			}
		}
		else {
			if(this.getArmed()==false) {
				researchObject();
			}
			else
				return;
		}
	}		
}	

