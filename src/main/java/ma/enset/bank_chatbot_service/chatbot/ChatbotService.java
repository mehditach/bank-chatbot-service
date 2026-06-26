package ma.enset.bank_chatbot_service.chatbot;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatbotService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    public ChatbotService(ChatClient.Builder chatClientBuilder, VectorStore vectorStore) {
        this.chatClient = chatClientBuilder.build();
        this.vectorStore = vectorStore;
    }

    public String askQuestion(String question) {
        // 1. chercher les documents les plus pertinents par rapport a la question
        List<Document> similarDocuments = vectorStore.similaritySearch(
                SearchRequest.query(question).withTopK(3)
        );

        String context = similarDocuments.stream()
                .map(Document::getContent)
                .collect(Collectors.joining("\n\n"));

        // 2. construire le prompt avec le contexte
        String systemPrompt = """
                Tu es un assistant virtuel pour ENSET Bank.
                Reponds aux questions des clients en utilisant uniquement les informations suivantes :
                
                %s
                
                Si la question n'est pas liee aux informations ci-dessus, dis poliment que tu ne peux repondre qu'aux questions concernant la banque.
                Reponds en francais, de maniere claire et concise.
                """.formatted(context);

        // 3. appeler le LLM avec le contexte
        return chatClient.prompt()
                .system(systemPrompt)
                .user(question)
                .call()
                .content();
    }
}