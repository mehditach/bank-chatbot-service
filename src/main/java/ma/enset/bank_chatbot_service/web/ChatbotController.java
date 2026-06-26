package ma.enset.bank_chatbot_service.web;

import lombok.AllArgsConstructor;
import ma.enset.bank_chatbot_service.chatbot.ChatbotService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class ChatbotController {

    private ChatbotService chatbotService;

    @GetMapping("/chatbot/ask")
    public String ask(@RequestParam String question) {
        return chatbotService.askQuestion(question);
    }
}