
public class Monster {

	//variables
	private final static int MIN_HEALTH=0;
	//monster types
	public final static int GOBLIN=1; 
	public final static int SKELETON=2;
	public final static int GUARDIAN=3;
	
	int monsterType;
	int health;
	int damage;
	boolean isALIVE;
	
	
	//constructors
	public Monster(int monsterType) {
		this.isALIVE = true;
		this.monsterType = monsterType;
		//set damage and health depending on monster type
		
		if (monsterType == GOBLIN) { 
			this.health = 10;
			this.damage = 15;
		} 
		else if (monsterType == SKELETON) {
			this.health = 15;
			this.damage = 10;
		}
		else if (monsterType == GUARDIAN) {
			this.health = 20;
			this.damage = 5;
		} else {
			System.out.println("Invalid monster type, defaulting to Goblin");
			this.monsterType = GOBLIN;
			this.health = 10;
			this.damage = 15;
		}
	}
	
	public void decreaseHEALTH(int damage) {
		this.health = this.health - damage; 
		if(this.health <= MIN_HEALTH) {
			this.isALIVE = false;
		}
	}
	
	//behaviors
}
