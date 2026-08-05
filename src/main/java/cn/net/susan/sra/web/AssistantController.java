package cn.net.susan.sra.web;
import cn.net.susan.sra.domain.*;
import cn.net.susan.sra.service.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/assistant")
public class AssistantController {
    private final ShoppingAssistantService chatService;
    private final RecommendationService recommendationService;
    public AssistantController(ShoppingAssistantService chatService, RecommendationService recommendationService) {
        this.chatService = chatService; this.recommendationService = recommendationService;
    }
    @PostMapping("/chat") public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest request) { return ResponseEntity.ok(new ChatResponse(chatService.chat(request))); }
    @PostMapping("/recommendations") public ResponseEntity<RecommendationResponse> recommend(@RequestBody RecommendationRequest request) { return ResponseEntity.ok(recommendationService.recommend(request)); }
}
