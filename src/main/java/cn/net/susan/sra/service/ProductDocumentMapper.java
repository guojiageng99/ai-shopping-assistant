package cn.net.susan.sra.service;

import cn.net.susan.sra.client.dto.ProductSummary;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

@Component
public class ProductDocumentMapper {
    public Document toDocument(ProductSummary product) {
        String id = UUID.nameUUIDFromBytes(product.id().getBytes(StandardCharsets.UTF_8)).toString();
        String content = "商品名称: %s%n价格: %s%n分类: %s%n品牌: %s%n描述: %s".formatted(
                value(product.name()), value(product.price()), value(product.categoryName()),
                value(product.brandName()), value(product.detail()));
        Map<String, Object> metadata = new LinkedHashMap<>();
        metadata.put("productId", product.id());
        metadata.put("price", product.price() == null ? 0 : product.price().doubleValue());
        metadata.put("stock", product.stock() == null ? 0 : product.stock());
        metadata.put("category", value(product.categoryName()));
        metadata.put("brand", value(product.brandName()));
        return new Document(id, content, metadata);
    }

    private String value(Object value) { return value == null ? "" : String.valueOf(value); }
}
