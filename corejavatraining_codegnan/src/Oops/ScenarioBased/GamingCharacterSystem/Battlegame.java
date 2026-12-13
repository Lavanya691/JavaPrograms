package Oops.ScenarioBased.GamingCharacterSystem;

public abstract class Battlegame {
	private String name;
	private int health;
	private int attackpower;
	
	
	public Battlegame(String name, int health, int attackpower) {
		this.name = name;
		this.health = health;
		this.attackpower = attackpower;
	}
	public String getName() {
		return name;
	}
	public int getHealth() {
		return health;
	}
	public int getAttackpower() {
		return attackpower;
	}
	public void setHealth(int health) {
		if(health>=0)
		this.health = health;
	}
	
	public void display() {
		System.out.println("Character Name : " +name);
		System.out.println("Health : " +health);
		System.out.println("Attack Power : " +attackpower);
	}
	
	//Health Update
	public void takeDamage(int damage) {
		if(damage >0) {
		health = Math.max(0, health - damage); // when health goeas to negative it becoomes 0 
	}
	}
	
	public abstract void attack();
	

}
