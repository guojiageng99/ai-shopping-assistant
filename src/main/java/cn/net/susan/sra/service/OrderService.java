package cn.net.susan.sra.service;
import cn.net.susan.sra.domain.*; import org.springframework.stereotype.Service;
import java.math.BigDecimal; import java.time.Instant; import java.util.*; import java.util.concurrent.ConcurrentHashMap; import java.util.concurrent.atomic.AtomicLong;
@Service public class OrderService {
 private final CartService cartService; private final Map<String,OrderSummary> orders=new ConcurrentHashMap<>(); private final AtomicLong serial=new AtomicLong();
 public OrderService(CartService cartService){this.cartService=cartService;}
 public OrderSummary confirm(Long userId,List<Long> ids){return build(userId,ids,"PENDING_CONFIRMATION");}
 public OrderSummary submit(Long userId,List<Long> ids){OrderSummary preview=build(userId,ids,"PENDING_PAYMENT"); String no="SRA"+System.currentTimeMillis()+serial.incrementAndGet(); OrderSummary order=new OrderSummary(no,"PENDING_PAYMENT",Instant.now(),preview.items(),preview.totalAmount());orders.put(no,order);return order;}
 public List<OrderSummary> list(){return orders.values().stream().sorted(Comparator.comparing(OrderSummary::createdAt).reversed()).toList();}
 public Optional<OrderSummary> detail(String orderNo){return Optional.ofNullable(orders.get(orderNo));}
 private OrderSummary build(Long userId,List<Long> ids,String status){List<CartItem> cart=cartService.query(userId).items(); List<OrderItem> items=cart.stream().filter(i->ids==null||ids.isEmpty()||ids.contains(i.cartItemId())).map(i->new OrderItem(i.productId(),i.title(),i.price(),i.quantity())).toList(); BigDecimal total=items.stream().map(i->i.price().multiply(BigDecimal.valueOf(i.quantity()))).reduce(BigDecimal.ZERO,BigDecimal::add);return new OrderSummary("PREVIEW",status,Instant.now(),items,total);}
}
