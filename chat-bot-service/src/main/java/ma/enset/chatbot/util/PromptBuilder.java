package ma.enset.chatbot.util;

import ma.enset.chatbot.model.ConversationMessage;

import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
public class PromptBuilder {

    private final String systemPrompt;

    public PromptBuilder(ResourceLoader resourceLoader) {

        try {
            Resource resource = resourceLoader.getResource(
                    "classpath:prompts/assistant-system-prompt.txt"
            );

            try (var inputStream = resource.getInputStream()) {
                this.systemPrompt = new String(
                        inputStream.readAllBytes(),
                        StandardCharsets.UTF_8
                );
            }

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Impossible de charger le prompt de l'assistant",
                    exception
            );
        }
    }

    public String buildSystemPrompt() {
        return systemPrompt;
    }

    // Transformer l'historique en contexte textuel
    public String buildConversationContext(
            List<ConversationMessage> history) {

        if (history == null || history.isEmpty()) {
            return "C'est le début de cette conversation.";
        }

        StringBuilder context = new StringBuilder();

        context.append("Historique de la conversation :\n");

        for (ConversationMessage message : history) {

            String role = message.role().equals("USER")
                    ? "Utilisateur"
                    : "Assistant";

            context.append(role)
                    .append(" : ")
                    .append(message.content())
                    .append("\n");
        }

        return context.toString();
    }
}