package cn.net.susan.sra.task;

import cn.net.susan.sra.service.ProductIngestionService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(prefix = "sra.ingestion", name = "enabled", havingValue = "true")
public class DataSyncTask {
    private final ProductIngestionService ingestionService;
    public DataSyncTask(ProductIngestionService ingestionService) { this.ingestionService = ingestionService; }
    @Scheduled(cron = "${sra.ingestion.cron}")
    public void syncProducts() { ingestionService.ingestProducts(); }
}
