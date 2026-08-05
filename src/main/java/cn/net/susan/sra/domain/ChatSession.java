package cn.net.susan.sra.domain;
import java.time.Instant;
public record ChatSession(String id,String title,Instant createdAt,Instant updatedAt,int messageCount) {}
