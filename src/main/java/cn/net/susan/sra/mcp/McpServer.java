package cn.net.susan.sra.mcp;
import cn.net.susan.sra.domain.ApiResponse;import java.util.Map;
public interface McpServer {String serverName();ApiResponse<Object> invoke(String toolName,Map<String,Object> arguments);}
