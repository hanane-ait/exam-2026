package ma.enset.chatbot.dto;

import java.util.UUID;

public class ChatResponse {

    private UUID conversationId;
    private String response;

    public ChatResponse() {
    }

    public ChatResponse(UUID conversationId, String response) {
        this.conversationId = conversationId;
        this.response = response;
    }

    public UUID getConversationId() {
        return conversationId;
    }

    public void setConversationId(UUID conversationId) {
        this.conversationId = conversationId;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
}