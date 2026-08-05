package cn.net.susan.sra.tools;

import cn.net.susan.sra.domain.*;
import cn.net.susan.sra.service.CartService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class CartTools {
    private static final Pattern NUMBER = Pattern.compile("\\d+");
    private final CartService cartService;
    public CartTools(CartService cartService) { this.cartService = cartService; }
    @Tool(description = "将商品加入购物车，参数为用户ID、商品ID、商品名称、价格、数量")
    public OperationResult addCartItem(Long userId, String productId, String title, BigDecimal price, Integer quantity) { return cartService.add(userId, productId, title, price, quantity == null ? 1 : quantity); }
    @Tool(description = "修改购物车条目数量，参数为用户ID、购物车条目ID和数量")
    public OperationResult updateCartItemQuantity(Long userId, String cartItemId, Integer quantity) { Long id = parseId(cartItemId); return id == null ? OperationResult.fail("INVALID_CART_ITEM_ID", "购物车条目 ID 解析失败") : cartService.updateQuantity(userId, id, quantity == null ? 1 : quantity); }
    @Tool(description = "删除购物车条目，参数为用户ID和购物车条目ID")
    public OperationResult deleteCartItem(Long userId, String cartItemId) { Long id = parseId(cartItemId); return id == null ? OperationResult.fail("INVALID_CART_ITEM_ID", "购物车条目 ID 解析失败") : cartService.delete(userId, id); }
    @Tool(description = "查询用户当前购物车") public CartResponse queryCart(Long userId) { return cartService.query(userId); }
    @Tool(description = "清空用户购物车") public OperationResult clearCart(Long userId) { return cartService.clear(userId); }
    private Long parseId(String value) { if (value == null) return null; Matcher matcher = NUMBER.matcher(value); return matcher.find() ? Long.valueOf(matcher.group()) : null; }
}
