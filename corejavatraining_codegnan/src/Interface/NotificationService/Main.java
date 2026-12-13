package Interface.NotificationService;

public class Main {

	public static void main(String[] args) {
		Notification n = new Email();
		Notification n1 = new SMS();
		Notification n2 = new Wp();
		
		n.send("Hellooooo............");
		n1.send("Hellooooo............");
		n2.send("Hellooooo............");
		
	}

}
