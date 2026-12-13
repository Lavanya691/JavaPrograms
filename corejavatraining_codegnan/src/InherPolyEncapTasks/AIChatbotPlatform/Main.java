package InherPolyEncapTasks.AIChatbotPlatform;

public class Main {

	public static void main(String[] args) {
		ChatBot c1 = new CustomerSupportBot(101, "HelpDesk AI", "1.0", "OpenAI");
		ChatBot c2 = new CodeAssistantBot(102, "CodeMaster AI", "2.0", "Codegnan");
        ChatBot c3 = new  HealthcareBot(103, "HealthCare AI", "1.5", "HealthTech");

	        System.out.println("========== Customer Support Bot ==========");
	        System.out.println("Bot ID         : " + c1.getBotID());
	        System.out.println("Bot Name       : " + c1.getBotname());
	        System.out.println("Version        : " + c1.getVersion());
	        System.out.println("Developer Name : " + c1.getDevelopername());

	        c1.generateResponse("Where is my order?");

	        System.out.println("\n========== Code Assistant Bot ==========");
	        System.out.println("Bot ID         : " + c2.getBotID());
	        System.out.println("Bot Name       : " + c2.getBotname());
	        System.out.println("Version        : " + c2.getVersion());
	        System.out.println("Developer Name : " + c2.getDevelopername());

	        c2.generateResponse("Explain Java inheritance.");

	        System.out.println("\n========== Healthcare Bot ==========");
	        System.out.println("Bot ID         : " + c3.getBotID());
	        System.out.println("Bot Name       : " + c3.getBotname());
	        System.out.println("Version        : " + c3.getVersion());
	        System.out.println("Developer Name : " + c3.getDevelopername());

	        c3.generateResponse("How can I maintain a healthy lifestyle?");

	}


}
