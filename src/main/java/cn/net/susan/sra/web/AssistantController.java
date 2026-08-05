package cn.net.susan.sra.web;
import cn.net.susan.sra.domain.*;
import cn.net.susan.sra.service.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/assistant")
public class AssistantController {
    private final ShoppingAssistantService chatService;
    private final RecommendationService recommendationService;
    private final CartCommandRouter cartCommandRouter;
    private final ChatHistoryService chatHistoryService;
    private final OrderCommandRouter orderCommandRouter;
    private final PaymentCommandRouter paymentCommandRouter;
    public AssistantController(ShoppingAssistantService chatService, RecommendationService recommendationService, CartCommandRouter cartCommandRouter, ChatHistoryService chatHistoryService, OrderCommandRouter orderCommandRouter, PaymentCommandRouter paymentCommandRouter) {
        this.chatService = chatService; this.recommendationService = recommendationService; this.cartCommandRouter = cartCommandRouter; this.chatHistoryService = chatHistoryService; this.orderCommandRouter=orderCommandRouter;this.paymentCommandRouter=paymentCommandRouter;
    }
    @PostMapping("/chat") public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest request) {
        var products = recommendationService.recommend(new RecommendationRequest(request.message())).items();
        String cartAnswer = cartCommandRouter.handle(request.message(), products);
        if (cartAnswer != null) { chatHistoryService.append(1L,"user",request.message()); chatHistoryService.append(1L,"assistant",cartAnswer); return ResponseEntity.ok(new ChatResponse(cartAnswer, List.of())); }
        String orderAnswer=orderCommandRouter.handle(request.message());
        if(orderAnswer!=null){chatHistoryService.append(1L,"user",request.message());chatHistoryService.append(1L,"assistant",orderAnswer);return ResponseEntity.ok(new ChatResponse(orderAnswer,List.of()));}
        String paymentAnswer=paymentCommandRouter.handle(request.message());
        if(paymentAnswer!=null){chatHistoryService.append(1L,"user",request.message());chatHistoryService.append(1L,"assistant",paymentAnswer);return ResponseEntity.ok(new ChatResponse(paymentAnswer,List.of()));}
        String answer = products.isEmpty() ? chatService.chat(request) : "我为你挑选了以下商品，供你参考：";
        chatHistoryService.append(1L,"user",request.message()); chatHistoryService.append(1L,"assistant",answer); return ResponseEntity.ok(new ChatResponse(answer, products));
    }
    @PostMapping("/recommendations") public ResponseEntity<RecommendationResponse> recommend(@RequestBody RecommendationRequest request) { return ResponseEntity.ok(recommendationService.recommend(request)); }
    @GetMapping("/recommendations/daily") public ResponseEntity<RecommendationResponse> daily() { return ResponseEntity.ok(recommendationService.getDailyPicks()); }
    @GetMapping("/recommendations/personalized") public ResponseEntity<RecommendationResponse> personalized(@RequestParam(defaultValue = "1") Long userId) { return ResponseEntity.ok(recommendationService.getPersonalized(userId)); }
}
