package cn.net.susan.sra.service;import org.junit.jupiter.api.Test;import static org.assertj.core.api.Assertions.assertThat;
class PromptServiceTest{@Test void identifiesToolIntent(){var p=new PromptService();assertThat(p.isToolIntent("帮我查订单")).isTrue();assertThat(p.buildShoppingPrompt("推荐键盘")).contains("智能商品助手");}}
