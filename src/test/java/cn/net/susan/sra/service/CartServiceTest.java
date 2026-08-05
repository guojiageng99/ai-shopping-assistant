package cn.net.susan.sra.service;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.assertThat;
class CartServiceTest { @Test void addsUpdatesAndDeletesCartItem() { CartService cart = new CartService(); cart.add(1L,"P1","键盘",BigDecimal.TEN,1); var item=cart.query(1L).items().get(0); cart.updateQuantity(1L,item.cartItemId(),2); assertThat(cart.query(1L).items().get(0).quantity()).isEqualTo(2); cart.delete(1L,item.cartItemId()); assertThat(cart.query(1L).items()).isEmpty(); } }
