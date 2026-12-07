package ma.enset.chatbot.controller;

import jakarta.validation.Valid;

import ma.enset.chatbot.dto.ChatRequest;
import ma.enset.chatbot.dto.ChatResponse;
import ma.enset.chatbot.mcp.McpConnectionManager;
import ma.enset.chatbot.service.ChatService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;
    private final McpConnectionManager mcpConnectionManager;

    public ChatController(
            ChatService chatService,
            McpConnectionManager mcpConnectionManager) {

        this.chatService = chatService;
        this.mcpConnectionManager = mcpConnectionManager;
    }

    // Envoyer un message à l'assistant
    @PostMapping
    public ResponseEntity<ChatResponse> chat(
            @Valid @RequestBody ChatRequest request) {

        ChatResponse response = chatService.chat(request);

        return ResponseEntity.ok(response);
    }

    // Vérifier l'état du chatbot et de l'intégration MCP
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {

        return ResponseEntity.ok(
                Map.of(
                        "chatbot", "UP",
                        "mcp", mcpConnectionManager.getConnectionStatus()
                )
        );
    }
}