package ma.enset.chatbot.mcp;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
public class McpToolService {

    private final ObjectProvider<ToolCallbackProvider> provider;

    public McpToolService(
            ObjectProvider<ToolCallbackProvider> provider) {

        this.provider = provider;
    }

    // Vérifier si un fournisseur d'outils MCP est disponible
    public boolean isAvailable() {
        return provider.getIfAvailable() != null;
    }

    // Récupérer le fournisseur d'outils MCP
    public ToolCallbackProvider getToolCallbackProvider() {
        return provider.getIfAvailable();
    }
}