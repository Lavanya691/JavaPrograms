package Oops.ScenarioBased.GamingCharacterSystem;

public class Warrior extends Battlegame{
	

	public Warrior(String name, int health) {
		super(name, health, 50);
	}

	@Override
	public void attack() {
		System.out.println("Warrior attacks using Sword ");
		System.out.println("Damage Caused : " + getAttackpower());
		
	}

}
