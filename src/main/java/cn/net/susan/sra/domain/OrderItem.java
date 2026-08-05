package cn.net.susan.sra.domain;
import java.math.BigDecimal;
public record OrderItem(String productId, String title, BigDecimal price, int quantity) {}
