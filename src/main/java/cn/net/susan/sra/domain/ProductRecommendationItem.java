package cn.net.susan.sra.domain;
import java.math.BigDecimal;
public record ProductRecommendationItem(String productId, String title, String reason, String spec, String brand,
                                        BigDecimal price, boolean inStock, String coverUrl, Integer saleCount) {
    public ProductRecommendationItem(String productId, String title, String reason, BigDecimal price, boolean inStock) {
        this(productId, title, reason, "", "", price, inStock, "", 0);
    }
}
