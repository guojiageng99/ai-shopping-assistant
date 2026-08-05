package cn.net.susan.sra.domain;
import jakarta.validation.constraints.NotBlank;
public record AfterSaleRequest(@NotBlank String tradeCode, String afterSaleType, String reason) {}
