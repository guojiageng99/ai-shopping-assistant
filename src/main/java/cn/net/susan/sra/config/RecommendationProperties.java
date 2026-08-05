package cn.net.susan.sra.config;

import cn.net.susan.sra.domain.ProductRecommendationItem;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "sra.recommendation")
public class RecommendationProperties {
    private boolean refreshEnabled;
    private String refreshCron;
    private DefaultRecommendations defaults = new DefaultRecommendations();
    public boolean isRefreshEnabled() { return refreshEnabled; }
    public void setRefreshEnabled(boolean refreshEnabled) { this.refreshEnabled = refreshEnabled; }
    public String getRefreshCron() { return refreshCron; }
    public void setRefreshCron(String refreshCron) { this.refreshCron = refreshCron; }
    public DefaultRecommendations getDefault() { return defaults; }
    public void setDefault(DefaultRecommendations value) { this.defaults = value; }
    public static class DefaultRecommendations {
        private List<ProductRecommendationItem> dailyPicks = new ArrayList<>();
        private List<ProductRecommendationItem> personalized = new ArrayList<>();
        public List<ProductRecommendationItem> getDailyPicks() { return dailyPicks; }
        public void setDailyPicks(List<ProductRecommendationItem> value) { this.dailyPicks = value; }
        public List<ProductRecommendationItem> getPersonalized() { return personalized; }
        public void setPersonalized(List<ProductRecommendationItem> value) { this.personalized = value; }
    }
}
