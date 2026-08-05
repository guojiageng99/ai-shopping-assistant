package cn.net.susan.sra.domain;
import jakarta.validation.constraints.NotBlank;
public record PaymentRequest(@NotBlank String tradeCode, String payChannel) {}
