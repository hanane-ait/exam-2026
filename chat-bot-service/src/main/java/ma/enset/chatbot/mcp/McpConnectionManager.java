package ma.enset.chatbot.mcp;

import org.springframework.stereotype.Service;

@Service
public class McpConnectionManager {

    private final McpToolService mcpToolService;

    public McpConnectionManager(McpToolService mcpToolService) {
        this.mcpToolService = mcpToolService;
    }

    // Vérifier la disponibilité de l'intégration MCP
    public boolean isConnected() {
        return mcpToolService.isAvailable();
    }

    public String getConnectionStatus() {

        if (isConnected()) {
            return "MCP_TOOL_PROVIDER_AVAILABLE";
        }

        return "MCP_NOT_CONFIGURED";
    }
}