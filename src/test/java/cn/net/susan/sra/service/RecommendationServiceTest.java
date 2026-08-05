package cn.net.susan.sra.service;

import cn.net.susan.sra.config.RecommendationProperties;
import cn.net.susan.sra.domain.ProductRecommendationItem;
import org.junit.jupiter.api.Test;
import org.springframework.data.redis.core.RedisTemplate;
import java.math.BigDecimal;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class RecommendationServiceTest {
    @Test void returnsConfiguredDailyPicksWhenCacheIsUnavailable() {
        RecommendationProperties props = new RecommendationProperties();
        props.getDefault().setDailyPicks(List.of(new ProductRecommendationItem("P1", "默认推荐", "兜底数据", BigDecimal.ONE, true)));
        RecommendationService service = new RecommendationService(mock(RedisTemplate.class), props);
        assertThat(service.getDailyPicks().items()).extracting(ProductRecommendationItem::title).containsExactly("默认推荐");
    }
}
