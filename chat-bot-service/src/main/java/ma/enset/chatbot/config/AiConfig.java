package ma.enset.chatbot.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public ChatClient chatClient(
            ChatModel chatModel,
            ObjectProvider<ToolCallbackProvider> mcpToolCallbackProvider) {

        ChatClient.Builder builder = ChatClient.builder(chatModel);

        // Ajouter les outils MCP lorsqu'ils sont disponibles
        ToolCallbackProvider provider = mcpToolCallbackProvider.getIfAvailable();

        if (provider != null) {
            builder.defaultToolCallbacks(provider);
        }

        return builder.build();
    }
}