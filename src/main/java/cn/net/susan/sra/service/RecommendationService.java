package cn.net.susan.sra.service;
import cn.net.susan.sra.domain.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.redis.core.RedisTemplate;
import cn.net.susan.sra.config.RecommendationProperties;
@Service
public class RecommendationService {
    private static final String DAILY_KEY = "rec:daily_picks";
    private static final String PERSONALIZED_PREFIX = "rec:personalized:";
    private final RedisTemplate<String, Object> redisTemplate;
    private final RecommendationProperties properties;
    public RecommendationService(RedisTemplate<String, Object> redisTemplate, RecommendationProperties properties) {
        this.redisTemplate = redisTemplate; this.properties = properties;
    }
    public RecommendationResponse recommend(RecommendationRequest request) {
        return new RecommendationResponse(List.of(
            new ProductRecommendationItem("P1001", "Keychron K2 Pro 机械键盘", "适合长时间编码，支持多设备，预算友好", "红轴 / 87 键", "Keychron", new BigDecimal("988.00"), true, "", 1024),
            new ProductRecommendationItem("P1002", "Sony WH-1000XM5 降噪耳机", "旗舰降噪，适合通勤与专注工作", "曜石黑", "Sony", new BigDecimal("2399.00"), true, "", 12000),
            new ProductRecommendationItem("P1003", "Logitech MX Master 3S 鼠标", "人体工学设计，适合办公与编程", "石墨黑", "Logitech", new BigDecimal("699.00"), true, "", 5600)
        ));
    }
    @SuppressWarnings("unchecked")
    public RecommendationResponse getDailyPicks() {
        try { Object cached = redisTemplate.opsForValue().get(DAILY_KEY); if (cached instanceof List<?> list && !list.isEmpty()) return new RecommendationResponse((List<ProductRecommendationItem>) list); }
        catch (Exception ignored) { }
        return new RecommendationResponse(properties.getDefault().getDailyPicks());
    }
    @SuppressWarnings("unchecked")
    public RecommendationResponse getPersonalized(Long userId) {
        try { Object cached = redisTemplate.opsForValue().get(PERSONALIZED_PREFIX + userId); if (cached instanceof List<?> list && !list.isEmpty()) return new RecommendationResponse((List<ProductRecommendationItem>) list); }
        catch (Exception ignored) { }
        return new RecommendationResponse(properties.getDefault().getPersonalized());
    }
    public void refreshDailyPicksCache() { writeCache(DAILY_KEY, properties.getDefault().getDailyPicks()); }
    public void refreshPersonalizedCache(Long userId) { writeCache(PERSONALIZED_PREFIX + userId, properties.getDefault().getPersonalized()); }
    private void writeCache(String key, List<ProductRecommendationItem> items) { try { redisTemplate.opsForValue().set(key, items); } catch (Exception ignored) { } }
}
