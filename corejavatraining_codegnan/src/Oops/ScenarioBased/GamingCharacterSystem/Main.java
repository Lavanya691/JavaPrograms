package Oops.ScenarioBased.GamingCharacterSystem;

public class Main {
	public static void main(String[] args) {
		Battlegame b1 = new Warrior("Warrior", 100);
		Battlegame b2 = new Wizard("Wizard", 100);
		Battlegame b3 = new Archer("Archer", 100);
		
		Battlegame[] characters = {b1,b2,b3};
		
		// Display character details
		System.out.println("========= CHARACTER DETAILS ===========");
		
		for(Battlegame c : characters) {
			c.display();
			System.out.println();
		}
		
		// Character-specific attacks
		System.out.println("========= CHARACTER ATTACKS ===========");
		for(Battlegame c : characters) {
			c.attack();
			System.out.println();
		}
		
		//updating health 
		System.out.println("========= Health Update ============");
		b1.takeDamage(20);
		b1.takeDamage(30);
		b1.takeDamage(10);
		
		for(Battlegame c : characters) {
			System.out.println(c.getName() + "Health Updated : " + c.getHealth());
		}
		
		
		
	}
}
