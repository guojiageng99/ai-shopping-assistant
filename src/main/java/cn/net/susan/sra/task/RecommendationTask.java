package cn.net.susan.sra.task;

import cn.net.susan.sra.service.RecommendationService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(prefix = "sra.recommendation", name = "refresh-enabled", havingValue = "true")
public class RecommendationTask {
    private final RecommendationService service;
    public RecommendationTask(RecommendationService service) { this.service = service; }
    @Scheduled(cron = "${sra.recommendation.refresh-cron}")
    public void refresh() { service.refreshDailyPicksCache(); service.refreshPersonalizedCache(1L); }
}
