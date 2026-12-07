package ma.enset.chatbot.service;

import ma.enset.chatbot.model.ConversationMessage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
public class ConversationService {

    private final ConcurrentMap<UUID, Deque<ConversationMessage>> conversations =
            new ConcurrentHashMap<>();

    private final Clock clock;
    private final int maxMessages;

    public ConversationService(
            Clock clock,
            @Value("${chat.memory.max-messages:20}") int maxMessages) {

        this.clock = clock;
        this.maxMessages = maxMessages;
    }

    // Créer une nouvelle conversation
    public UUID createConversation() {
        UUID id = UUID.randomUUID();

        conversations.put(id, new ArrayDeque<>());

        return id;
    }

    // Récupérer l'historique d'une conversation
    public List<ConversationMessage> getHistory(UUID conversationId) {

        Deque<ConversationMessage> history =
                conversations.computeIfAbsent(
                        conversationId,
                        key -> new ArrayDeque<>()
                );

        synchronized (history) {
            return new ArrayList<>(history);
        }
    }

    // Ajouter un message à l'historique
    public void addMessage(
            UUID conversationId,
            String role,
            String content) {

        Deque<ConversationMessage> history =
                conversations.computeIfAbsent(
                        conversationId,
                        key -> new ArrayDeque<>()
                );

        synchronized (history) {

            history.addLast(
                    new ConversationMessage(
                            role,
                            content,
                            Instant.now(clock)
                    )
            );

            // Limiter la taille de l'historique
            while (history.size() > maxMessages) {
                history.removeFirst();
            }
        }
    }
}