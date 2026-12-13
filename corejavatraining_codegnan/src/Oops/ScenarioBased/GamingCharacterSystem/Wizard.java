package Oops.ScenarioBased.GamingCharacterSystem;

public class Wizard extends Battlegame{

	public Wizard(String name, int health) {
		super(name, health, 80);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void attack() {
		System.out.println("Wizard attacks using magic");
		System.out.println("Damage Caused : " +  getAttackpower());
		
	}

}
