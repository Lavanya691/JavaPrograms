package Oops.ScenarioBased.GamingCharacterSystem;

public class Archer extends Battlegame{

	public Archer(String name, int health) {
		super(name, health, 60);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void attack() {
		System.out.println("Archer attacks using arrow");
		System.out.println("Damage Caused : " +  getAttackpower());
		
	}

}
