package cn.net.susan.sra.domain;
import jakarta.validation.constraints.NotBlank;
public record OrderOperateRequest(@NotBlank(message = "订单号不能为空") String tradeCode) {}
