package cn.net.susan.sra.domain;
import java.time.Instant;
public record ChatHistoryEntry(String role, String content, Instant createdAt) {}
