package ma.enset.chatbot.service;

import ma.enset.chatbot.dto.ChatRequest;
import ma.enset.chatbot.dto.ChatResponse;
import ma.enset.chatbot.exception.ChatException;
import ma.enset.chatbot.model.ConversationMessage;
import ma.enset.chatbot.util.PromptBuilder;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ChatService {

    private final ChatClient chatClient;
    private final ConversationService conversationService;
    private final PromptBuilder promptBuilder;

    public ChatService(
            ChatClient chatClient,
            ConversationService conversationService,
            PromptBuilder promptBuilder) {

        this.chatClient = chatClient;
        this.conversationService = conversationService;
        this.promptBuilder = promptBuilder;
    }

    public ChatResponse chat(ChatRequest request) {

        try {

            // Identifier ou créer une conversation
            UUID conversationId = request.getConversationId();

            if (conversationId == null) {
                conversationId = conversationService.createConversation();
            }

            // Récupérer l'historique avant le nouveau message
            List<ConversationMessage> history =
                    conversationService.getHistory(conversationId);

            String context =
                    promptBuilder.buildConversationContext(history);

            // Construire le prompt utilisateur
            String userPrompt = context
                    + "\n\nNouveau message de l'utilisateur :\n"
                    + request.getMessage();

            // Appeler OpenAI avec les outils MCP disponibles
            String answer = chatClient.prompt()
                    .system(promptBuilder.buildSystemPrompt())
                    .user(userPrompt)
                    .call()
                    .content();

            if (answer == null || answer.isBlank()) {
                throw new ChatException(
                        "Le modèle IA n'a retourné aucune réponse"
                );
            }

            // Enregistrer les deux messages
            conversationService.addMessage(
                    conversationId,
                    "USER",
                    request.getMessage()
            );

            conversationService.addMessage(
                    conversationId,
                    "ASSISTANT",
                    answer
            );

            return new ChatResponse(conversationId, answer);

        } catch (ChatException exception) {
            throw exception;

        } catch (Exception exception) {

            throw new ChatException(
                    "Une erreur est survenue lors du traitement du message",
                    exception
            );
        }
    }
}