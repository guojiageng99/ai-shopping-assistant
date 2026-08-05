package cn.net.susan.sra.service;

import cn.net.susan.sra.client.dto.ProductSummary;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.assertThat;

class ProductDocumentMapperTest {
    private final ProductDocumentMapper mapper = new ProductDocumentMapper();
    @Test void mapsProductToSearchableDocumentWithStableId() {
        ProductSummary product = new ProductSummary("P1001", "Keychron K2 Pro", new BigDecimal("988"), "键盘", "Keychron", "红轴机械键盘", 12);
        var first = mapper.toDocument(product);
        var second = mapper.toDocument(product);
        assertThat(first.getId()).isEqualTo(second.getId());
        assertThat(first.getText()).contains("商品名称: Keychron K2 Pro", "描述: 红轴机械键盘");
        assertThat(first.getMetadata()).containsEntry("productId", "P1001").containsEntry("stock", 12);
    }
}
