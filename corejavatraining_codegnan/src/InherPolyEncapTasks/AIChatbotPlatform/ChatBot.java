package InherPolyEncapTasks.AIChatbotPlatform;

public class ChatBot {
	private int botID;
	private String botname;
	private String version;
	private String developername;
	private final String API_key = "12345678";
	public ChatBot(int botID, String botname, String version, String developername) {
		super();
		
		this.botID = botID;
		this.botname = botname;
		this.version = version;
		this.developername = developername;
	}
	public int getBotID() {
		return botID;
	}
	public void setBotID(int botID) {
		this.botID = botID;
	}
	public String getBotname() {
		return botname;
	}
	public void setBotname(String botname) {
		this.botname = botname;
	}
	public String getVersion() {
		return version;
	}
	public void setVersion(String version) {
		this.version = version;
	}
	public String getDevelopername() {
		return developername;
	}
	public void setDevelopername(String developername) {
		this.developername = developername;
	}

	
	public void generateResponse(String prompt) {
	    System.out.println("General chatbot response");
	}

}

//child 1
class CustomerSupportBot extends ChatBot{


	public CustomerSupportBot(int botID, String botname, String version, String developername) {
		super(botID,botname,version,developername);
	}


	@Override
	public void generateResponse(String prompt) {
	    System.out.println("User Prompt    : "+prompt);
	    System.out.println("Bot Response   : Hello! I can help you track your order.\n" + 
	    "\t\t Please provide your order ID.");
	}
}
	

class CodeAssistantBot extends ChatBot{

	public CodeAssistantBot(int botID, String botname, String version, String developername) {
		super(botID, botname, version, developername);
		
	}
	@Override
	public void generateResponse(String prompt) {
	    System.out.println("User Prompt    : "+prompt);
	    System.out.println("Bot Response   : Inheritance is an OOP concept where one class\n" + 
	                      "\t\t acquires properties and methods of another class.");
	}
	
}

//child 3
class HealthcareBot extends ChatBot {

	public HealthcareBot(int botID, String botname, String version, String developername) {
		super(botID, botname, version, developername);
		
	}

    @Override
    public void generateResponse(String prompt) {

        System.out.println("User Prompt    : " + prompt);
        System.out.println("Bot Response   : I can provide general health information.\r\n"
        		+ "                 For personal medical advice, consult a qualified\r\n"
        		+ "                 healthcare professional.");
    }
}
	
	
	
	
	
