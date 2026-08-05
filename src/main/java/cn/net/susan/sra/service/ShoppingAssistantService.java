package cn.net.susan.sra.service;
import cn.net.susan.sra.domain.ChatRequest;
import org.springframework.stereotype.Service;
@Service
public class ShoppingAssistantService {
    public String chat(ChatRequest request) {
        return "智能推荐助手暂未接入大模型，当前收到的问题是：" + request.message();
    }
}
