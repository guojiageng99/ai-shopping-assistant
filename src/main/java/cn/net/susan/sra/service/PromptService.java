package cn.net.susan.sra.service;
import org.springframework.stereotype.Service;
@Service public class PromptService {public String buildShoppingPrompt(String userMessage){return "你是智能商品助手小马。请基于可靠商品信息回答，涉及下单、取消、支付、售后等写操作时必须先确认用户意图。用户问题："+(userMessage==null?"":userMessage);}public boolean isToolIntent(String message){return message!=null&&message.matches(".*(购物车|订单|支付|付款|退货|退款|评价|收货).*" );}}
