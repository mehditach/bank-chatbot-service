package ma.enset.bank_chatbot_service.chatbot;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.util.List;

@Configuration
public class RagConfig {

    @Value("classpath:/docs/bank-info.txt")
    private Resource bankInfoResource;

    @Bean
    public VectorStore vectorStore(EmbeddingModel embeddingModel) {
        SimpleVectorStore vectorStore = SimpleVectorStore.builder(embeddingModel).build();

        // charger le document texte
        TextReader textReader = new TextReader(bankInfoResource);
        textReader.getCustomMetadata().put("filename", "bank-info.txt");
        List<Document> documents = textReader.get();

        // decouper en petits morceaux (chunks)
        TokenTextSplitter textSplitter = new TokenTextSplitter();
        List<Document> chunks = textSplitter.apply(documents);

        // ajouter les chunks au vector store
        vectorStore.add(chunks);

        return vectorStore;
    }
}