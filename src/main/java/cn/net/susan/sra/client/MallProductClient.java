package cn.net.susan.sra.client;

import cn.net.susan.sra.client.dto.ProductPage;
import cn.net.susan.sra.client.dto.ProductSearchCondition;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "mall-product-api", contextId = "productFeignClient", url = "${sra.product-service.url}")
public interface MallProductClient {
    @PostMapping("/v1/product/searchByPage")
    ProductPage searchByPage(@RequestBody ProductSearchCondition condition);
}
