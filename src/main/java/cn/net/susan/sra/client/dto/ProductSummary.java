package cn.net.susan.sra.client.dto;

import java.math.BigDecimal;

public record ProductSummary(String id, String name, BigDecimal price, String categoryName, String brandName,
                             String detail, Integer stock) {}
