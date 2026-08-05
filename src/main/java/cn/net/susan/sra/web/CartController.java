package cn.net.susan.sra.web;
import cn.net.susan.sra.domain.CartResponse;
import cn.net.susan.sra.service.CartService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController @RequestMapping("/api/cart")
public class CartController { private final CartService cartService; public CartController(CartService cartService) { this.cartService = cartService; } @GetMapping public CartResponse cart() { return cartService.query(1L); } }
