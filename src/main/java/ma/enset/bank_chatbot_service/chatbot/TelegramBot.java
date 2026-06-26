package ma.enset.bank_chatbot_service.chatbot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class TelegramBot extends TelegramLongPollingBot {

    @Value("${telegram.bot.username}")
    private String botUsername;

    @Value("${telegram.bot.token}")
    private String botToken;

    private final ChatbotService chatbotService;

    public TelegramBot(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        System.out.println("Message Telegram recu: " + update);
        if (update.hasMessage() && update.getMessage().hasText()) {
            String userQuestion = update.getMessage().getText();
            Long chatId = update.getMessage().getChatId();

            // obtenir la reponse du chatbot RAG
            String response = chatbotService.askQuestion(userQuestion);

            SendMessage message = new SendMessage();
            message.setChatId(chatId.toString());
            message.setText(response);

            try {
                execute(message);
            } catch (TelegramApiException e) {
                System.out.println("Erreur envoi message Telegram: " + e.getMessage());
            }
        }
    }
}