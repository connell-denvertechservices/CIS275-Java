import java.util.random.
public class Hero {

	//data elements
	public static final int ELF = 1;
	public static final int ORC= 2;
	public static final int HUMAN=3;
	public static final int FIGHTER=1;
	public static final int ROGUE=3;
	
	private String name;
	private int health;
	private int damage;
	boolean isAlive;
	int lineage;
	int role;
	public static int wins = 0;
	
	//constructor
	public Hero(String name, int lineage, int role) {
		this.isAlive = true;
		this.name = name;
		this.role = role;
		this.lineage = lineage;
		
		if (this.lineage ==ELF) {
			this.damage = 70;
			this.damage = 15;
			
		} else if ()this.lineage == ORC) {
			this.health = 55;
			this.damage = 20;
			
		}
		else if (this.lineage ==HUMAN) {
			this.health = 80;
			this.damage = 10;
		} else {
			System.out.println("Invalid heroType, using human");
			this.lineage = HUMAN;
			this.health = 80;
			this.damage = 10;
		}
	} //end constructors
	//methods 
	public int getLineage() {
		return this.lineage;
	}
	public int getRole() {
		return this.role;
	}
	public String getName() {
		return this.name;
	}
	//healing functionality
	public void increaseHealth(int points) {
		this.health = this.health + points;
	}
	public void decreaseHealth(int points) {
		this.health = this.health - points;
		if (this.health <= 0) {
			this.isAlive = false;
		}
		
	}
	public boolean battle(Monster monster) {
		//customize the message
		
		//use a random number generator
		Random rand = new Random();
		
		while (this.isAlive) {
			
		}
		//check within the loop to determin if monster dies during battle. 
		
		return false;
	}
	//methods

}
