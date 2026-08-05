package cn.net.susan.sra.workflow;import org.junit.jupiter.api.Test;import static org.assertj.core.api.Assertions.assertThat;
class ConversationWorkflowServiceTest{@Test void routesWorkflowToBusinessNode(){var s=new ConversationWorkflowService().start("after-sale","我要退货");assertThat(s.currentNode()).isEqualTo("AFTER_SALE_RULE");}}
