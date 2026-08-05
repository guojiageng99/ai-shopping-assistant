package cn.net.susan.sra.service;
import cn.net.susan.sra.domain.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
@Service
public class RecommendationService {
    public RecommendationResponse recommend(RecommendationRequest request) {
        return new RecommendationResponse(List.of(
            new ProductRecommendationItem("P1001", "Keychron K2 Pro 机械键盘", "适合长时间编码，支持多设备，预算友好", new BigDecimal("988.00"), true),
            new ProductRecommendationItem("P1002", "Sony WH-1000XM5 降噪耳机", "旗舰降噪，适合通勤与专注工作", new BigDecimal("2399.00"), true),
            new ProductRecommendationItem("P1003", "Logitech MX Master 3S 鼠标", "人体工学设计，适合办公与编程", new BigDecimal("699.00"), true)
        ));
    }
}
