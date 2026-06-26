package ma.enset.bank_chatbot_service;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankChatbotServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankChatbotServiceApplication.class, args);
	}

	@PostConstruct
	public void testStartup() {
		System.out.println("######## APPLICATION DEMARREE - TEST LOG ########");
	}
}