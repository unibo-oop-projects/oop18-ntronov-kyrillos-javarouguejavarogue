package javarogue.character;

public class EasyEnemy extends Enemy{

	public EasyEnemy(int x, int y, int radius) {
		super(x,y,10,3,2,radius,false,false);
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
