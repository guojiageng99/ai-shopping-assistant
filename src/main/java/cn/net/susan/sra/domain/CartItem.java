package cn.net.susan.sra.domain;

import java.math.BigDecimal;

public record CartItem(Long cartItemId, String productId, String title, BigDecimal price, int quantity) {}
