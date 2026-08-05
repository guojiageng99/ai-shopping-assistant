package cn.net.susan.sra.service;import org.junit.jupiter.api.Test;import static org.assertj.core.api.Assertions.assertThat;
class ChatSessionServiceTest{@Test void isolatesHistoriesBySession(){var s=new ChatSessionService();var a=s.create("A");var b=s.create("B");s.append(a.id(),"user","你好");assertThat(s.history(a.id())).hasSize(1);assertThat(s.history(b.id())).isEmpty();}}
