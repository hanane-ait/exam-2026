package ma.enset.chatbot;

import ma.enset.chatbot.controller.ChatController;
import ma.enset.chatbot.dto.ChatResponse;
import ma.enset.chatbot.mcp.McpConnectionManager;
import ma.enset.chatbot.service.ChatService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ChatController.class)
class ChatControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ChatService chatService;

    @MockitoBean
    private McpConnectionManager mcpConnectionManager;

    @Test
    void shouldReturnChatResponse() throws Exception {

        UUID conversationId = UUID.randomUUID();

        when(chatService.chat(any()))
                .thenReturn(
                        new ChatResponse(
                                conversationId,
                                "Bonjour, comment puis-je vous aider ?"
                        )
                );

        mockMvc.perform(
                        post("/api/chat")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                {
                                  "message": "Bonjour"
                                }
                                """)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.conversationId").value(
                        conversationId.toString()
                ))
                .andExpect(jsonPath("$.response").value(
                        "Bonjour, comment puis-je vous aider ?"
                ));
    }

    @Test
    void shouldRejectEmptyMessage() throws Exception {

        mockMvc.perform(
                        post("/api/chat")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                {
                                  "message": ""
                                }
                                """)
                )
                .andExpect(status().isBadRequest());
    }
}