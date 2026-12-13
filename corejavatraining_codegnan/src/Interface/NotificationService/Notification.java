package Interface.NotificationService;

public interface Notification {
	abstract void send(String msg);
}

class Email implements Notification{
	@Override 
	public void send(String msg) {
		System.out.println(msg +"is sent through Email");
	}
}

class SMS implements Notification{
	@Override 
	public void send(String msg) {
		System.out.println(msg +"is sent through SMS");
	}
}

class Wp implements Notification{
	@Override 
	public void send(String msg) {
		System.out.println(msg +"is sent through Whatsapp");
	}
}

/*
 * 2. Notification Service How would you use interfaces to solve this problem?
 * Create a NotificationChannel interface with a standard method like
 * send(recipient, message). Implement this interface in separate classes
 * (EmailNotification, SmsNotification, WhatsAppNotification), and use a factory
 * or preference lookup to pass the user's chosen implementation into the
 * notification service at runtime.
 
 
 * Which class should depend on the interface? The NotificationService (or the
 * high-level business class triggering notifications, such as OrderService)
 * should depend on the NotificationChannel interface rather than on any
 * concrete channel class.
 
 
 * What design benefits do you get from this approach?
 * 
 * Easy extensibility: New channels like Push Notifications can be added by
 * creating a new class without editing NotificationService.
 * 
 * Runtime flexibility: The system can dynamically switch channels based on each
 * user's preference.
 * 
 * Clean separation and testability: Channel-specific logic stays isolated, and
 * NotificationService can be unit-tested using a mock channel
 */
