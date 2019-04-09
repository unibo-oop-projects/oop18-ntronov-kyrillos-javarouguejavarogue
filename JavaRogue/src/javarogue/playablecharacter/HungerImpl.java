package javarogue.playablecharacter;

public class HungerImpl implements Hunger{

	private static final int MAX_HUNGER = 100;
	private int hungerLevel;
	
	public HungerImpl() {
		// TODO Auto-generated constructor stub
		this.hungerLevel = MAX_HUNGER;
	}
	@Override
	public int getCurrentHunger() {
		// TODO Auto-generated method stub
		return this.hungerLevel;
	}

	@Override
	public void decrease() {
		// TODO Auto-generated method stub
		if (this.hungerLevel > 0)
			this.hungerLevel--;
	}

	@Override
	public void addFood(int toAdd) {
		// TODO Auto-generated method stub
		final int uncappedReturnHungerLevel = this.hungerLevel + toAdd;
		this.hungerLevel = uncappedReturnHungerLevel > MAX_HUNGER ? MAX_HUNGER : uncappedReturnHungerLevel;
	}
	@Override
	public void refill() {
		// TODO Auto-generated method stub
		this.hungerLevel = MAX_HUNGER;
		
	}

}
