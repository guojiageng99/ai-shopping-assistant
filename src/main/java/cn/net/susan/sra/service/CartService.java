package cn.net.susan.sra.service;

import cn.net.susan.sra.domain.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CartService {
    private final AtomicLong ids = new AtomicLong();
    private final Map<Long, List<CartItem>> carts = new ConcurrentHashMap<>();
    public synchronized OperationResult add(Long userId, String productId, String title, BigDecimal price, int quantity) {
        if (productId == null || productId.isBlank()) return OperationResult.fail("INVALID_PRODUCT_ID", "商品 ID 不能为空");
        int safeQuantity = Math.max(quantity, 1);
        List<CartItem> items = carts.computeIfAbsent(userId, key -> new ArrayList<>());
        for (int index = 0; index < items.size(); index++) {
            CartItem item = items.get(index);
            if (item.productId().equals(productId)) { items.set(index, new CartItem(item.cartItemId(), productId, item.title(), item.price(), item.quantity() + safeQuantity)); return OperationResult.ok("已增加商品数量"); }
        }
        items.add(new CartItem(ids.incrementAndGet(), productId, title, price, safeQuantity));
        return OperationResult.ok("已加入购物车");
    }
    public synchronized OperationResult updateQuantity(Long userId, Long cartItemId, int quantity) {
        if (quantity < 1) return OperationResult.fail("INVALID_QUANTITY", "商品数量必须大于 0");
        List<CartItem> items = carts.get(userId);
        if (items == null) return OperationResult.fail("CART_ITEM_NOT_FOUND", "未找到该购物车条目");
        for (int index = 0; index < items.size(); index++) if (items.get(index).cartItemId().equals(cartItemId)) { CartItem item = items.get(index); items.set(index, new CartItem(item.cartItemId(), item.productId(), item.title(), item.price(), quantity)); return OperationResult.ok("购物车数量已更新"); }
        return OperationResult.fail("CART_ITEM_NOT_FOUND", "未找到该购物车条目");
    }
    public synchronized OperationResult delete(Long userId, Long cartItemId) {
        List<CartItem> items = carts.get(userId);
        if (items == null) return OperationResult.fail("CART_ITEM_NOT_FOUND", "未找到该购物车条目");
        return items.removeIf(item -> item.cartItemId().equals(cartItemId)) ? OperationResult.ok("已从购物车删除") : OperationResult.fail("CART_ITEM_NOT_FOUND", "未找到该购物车条目");
    }
    public synchronized OperationResult clear(Long userId) { carts.remove(userId); return OperationResult.ok("购物车已清空"); }
    public synchronized CartResponse query(Long userId) { return new CartResponse(List.copyOf(carts.getOrDefault(userId, List.of()))); }
}
