package cn.net.susan.sra.domain;
import jakarta.validation.constraints.*;
public record ReviewRequest(@NotBlank String tradeCode, @NotNull @Min(1) @Max(5) Integer score, @NotBlank String content) {}
