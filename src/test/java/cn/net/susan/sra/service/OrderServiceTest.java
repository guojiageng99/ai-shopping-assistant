package cn.net.susan.sra.service;
import org.junit.jupiter.api.Test;import java.math.BigDecimal;import static org.assertj.core.api.Assertions.assertThat;
class OrderServiceTest{@Test void submitsAnOrderFromCart(){CartService cart=new CartService();cart.add(1L,"P1","键盘",BigDecimal.TEN,2);OrderService orders=new OrderService(cart);var order=orders.submit(1L,null);assertThat(order.totalAmount()).isEqualByComparingTo("20");assertThat(orders.detail(order.orderNo())).isPresent();}}
