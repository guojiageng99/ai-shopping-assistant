package cn.net.susan.sra.domain;
import java.util.List;
public record OrderSubmitRequest(List<Long> cartItemIds) {}
