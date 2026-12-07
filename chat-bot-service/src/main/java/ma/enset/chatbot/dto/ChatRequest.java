package ma.enset.chatbot.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public class ChatRequest {

    private UUID conversationId;

    @NotBlank(message = "Le message ne doit pas être vide")
    private String message;

    public ChatRequest() {
    }

    public ChatRequest(UUID conversationId, String message) {
        this.conversationId = conversationId;
        this.message = message;
    }

    public UUID getConversationId() {
        return conversationId;
    }

    public void setConversationId(UUID conversationId) {
        this.conversationId = conversationId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}