package cn.net.susan.sra.domain;
import java.util.List;
public record ChatResponse(String answer, List<ProductRecommendationItem> products) {
    public ChatResponse(String answer) { this(answer, List.of()); }
}
