package cn.net.susan.sra.service;
import org.springframework.stereotype.Service;import java.util.regex.Pattern;
@Service public class PaymentCommandRouter {private final OrderService orders;public PaymentCommandRouter(OrderService orders){this.orders=orders;}public String handle(String text){if(!(text.contains("支付")||text.contains("付款")))return null;var m=Pattern.compile("(SRA\\d+)").matcher(text);return m.find()?orders.markPaid(m.group(1)).message():"请提供要支付的订单号，例如：支付订单 SRA123。";}}
