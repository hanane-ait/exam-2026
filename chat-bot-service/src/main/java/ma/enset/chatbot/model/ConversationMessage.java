package ma.enset.chatbot.model;

import java.time.Instant;

public record ConversationMessage(
        String role,
        String content,
        Instant timestamp
) {
}