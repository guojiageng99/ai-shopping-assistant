package cn.net.susan.sra.service;
import cn.net.susan.sra.domain.ChatRequest;
import org.springframework.stereotype.Service;
@Service
public class ShoppingAssistantService {
    private final ShoppingAgentService agent;
    public ShoppingAssistantService(ShoppingAgentService agent) { this.agent = agent; }
    public String chat(ChatRequest request) {
        return agent.chat(request);
    }
}
