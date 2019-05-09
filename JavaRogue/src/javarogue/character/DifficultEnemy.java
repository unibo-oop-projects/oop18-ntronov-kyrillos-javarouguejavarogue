package javarogue.character;

public class DifficultEnemy extends Enemy{

	private boolean step;
	
	public DifficultEnemy(int x, int y, int radius) {
		super(x,y,20,7,6,radius,false,false);
		this.step=true;
	}

	@Override
	public void movement() {

		if(step) {
			
			step=!step;
			if(this.getPresence()==true) {
				if(this.getArmed()==true) {
					//move randomly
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
		else {
			
			step=!step;
		}
	}
}
