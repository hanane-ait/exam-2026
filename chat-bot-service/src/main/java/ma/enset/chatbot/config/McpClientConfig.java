package ma.enset.chatbot.config;

import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class McpClientConfig {

    /*
     * La configuration du client MCP est définie dans application.properties.
     *
     * Spring AI crée automatiquement les clients MCP à partir des connexions
     * SSE configurées et expose les outils via ToolCallbackProvider.
     */
}