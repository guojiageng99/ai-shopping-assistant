package cn.net.susan.sra.domain;
import java.math.BigDecimal;
public record ProductRecommendationItem(String productId, String title, String reason, BigDecimal price, boolean inStock) {}
