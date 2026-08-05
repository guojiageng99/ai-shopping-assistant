package cn.net.susan.sra.service;

import cn.net.susan.sra.client.MallProductClient;
import cn.net.susan.sra.client.dto.ProductPage;
import cn.net.susan.sra.client.dto.ProductSearchCondition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductIngestionService {
    private static final Logger log = LoggerFactory.getLogger(ProductIngestionService.class);
    private static final int PAGE_SIZE = 50;
    private final MallProductClient productClient;
    private final ProductDocumentMapper documentMapper;
    private final VectorStore vectorStore;

    public ProductIngestionService(MallProductClient productClient, ProductDocumentMapper documentMapper, VectorStore vectorStore) {
        this.productClient = productClient;
        this.documentMapper = documentMapper;
        this.vectorStore = vectorStore;
    }

    @Async
    public void ingestProducts() {
        for (int pageNo = 1; ; pageNo++) {
            ProductPage page = productClient.searchByPage(new ProductSearchCondition(pageNo, PAGE_SIZE));
            if (page == null || page.safeList().isEmpty()) return;
            List<Document> documents = page.safeList().stream().map(documentMapper::toDocument).toList();
            vectorStore.add(documents);
            log.info("Synced {} product documents from page {}", documents.size(), pageNo);
            if (documents.size() < PAGE_SIZE) return;
        }
    }
}
