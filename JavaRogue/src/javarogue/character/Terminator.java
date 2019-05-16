package javarogue.character;

public class Terminator extends Enemy{

	public Terminator(int x, int y, int radius) {
		super(x,y,50,30,30,radius,false,true);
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
