package cn.net.susan.sra.client.dto;

import java.util.List;

public record ProductPage(List<ProductSummary> list) {
    public List<ProductSummary> safeList() { return list == null ? List.of() : list; }
}
