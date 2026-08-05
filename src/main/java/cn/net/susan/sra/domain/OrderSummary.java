package cn.net.susan.sra.domain;
import java.math.BigDecimal; import java.time.Instant; import java.util.List;
public record OrderSummary(String orderNo, String status, Instant createdAt, List<OrderItem> items, BigDecimal totalAmount) {}
