package cn.net.susan.sra.service;

import cn.net.susan.sra.domain.*;
import cn.net.susan.sra.tools.CartTools;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.regex.*;

@Service
public class CartCommandRouter {
    private static final Long DEMO_USER_ID = 1L;
    private static final Pattern NUMBER = Pattern.compile("(?:商品ID|条目ID|ID|id|数量)?\\s*[=:：]?\\s*(\\d+)");
    private final CartTools tools;
    public CartCommandRouter(CartTools tools) { this.tools = tools; }
    public String handle(String message, List<ProductRecommendationItem> recentProducts) {
        if (!isCartIntent(message)) return null;
        if (message.contains("清空")) return tools.clearCart(DEMO_USER_ID).message() + "\n" + format();
        if (contains(message, "查看|看看|查询|展示|显示")) return "当前购物车：\n" + format();
        if (contains(message, "删除|移除|去掉")) { Long id = number(message); return id == null ? "请提供要删除的购物车条目 ID。\n" + format() : tools.deleteCartItem(DEMO_USER_ID, String.valueOf(id)).message() + "\n" + format(); }
        if (contains(message, "改|修改|调整|设为|设置")) { Long id = number(message); Integer quantity = lastNumber(message); return id == null || quantity == null ? "请提供条目 ID 和目标数量。\n" + format() : tools.updateCartItemQuantity(DEMO_USER_ID, String.valueOf(id), quantity).message() + "\n" + format(); }
        ProductRecommendationItem product = productFor(message, recentProducts);
        return product == null ? "请说明要加入的商品 ID，或先让我为你推荐商品。" : tools.addCartItem(DEMO_USER_ID, product.productId(), product.title(), product.price(), 1).message() + "\n" + format();
    }
    private boolean isCartIntent(String value) { return value.contains("购物车") || contains(value, "加入|添加|放入|加到|购买|删除|移除|清空") || value.matches(".*第[一二三四五六七八九十0-9]+个.*"); }
    private boolean contains(String value, String regex) { return Pattern.compile(regex).matcher(value).find(); }
    private Long number(String value) { Matcher m = NUMBER.matcher(value); return m.find() ? Long.valueOf(m.group(1)) : null; }
    private Integer lastNumber(String value) { Matcher m = Pattern.compile("(\\d+)").matcher(value); Integer last = null; while (m.find()) last = Integer.valueOf(m.group(1)); return last; }
    private ProductRecommendationItem productFor(String message, List<ProductRecommendationItem> products) { if (products == null || products.isEmpty()) return null; Matcher index = Pattern.compile("第([1-9])个").matcher(message); if (index.find()) { int i = Integer.parseInt(index.group(1)) - 1; if (i < products.size()) return products.get(i); } Long id = number(message); if (id != null) return products.stream().filter(p -> p.productId().replaceAll("\\D", "").equals(String.valueOf(id))).findFirst().orElse(products.get(0)); return products.get(0); }
    private String format() { CartResponse cart = tools.queryCart(DEMO_USER_ID); if (cart.items().isEmpty()) return "（空）"; return cart.items().stream().map(item -> "%s × %d（商品ID=%s，条目ID=%d）".formatted(item.title(), item.quantity(), item.productId(), item.cartItemId())).reduce((a,b) -> a + "\n" + b).orElse("（空）"); }
}
