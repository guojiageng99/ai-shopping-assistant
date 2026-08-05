package cn.net.susan.sra.workflow;
import java.util.LinkedHashMap;import java.util.Map;
public class WorkflowState {private String currentNode="DISPATCH";private final Map<String,Object> values=new LinkedHashMap<>();public String currentNode(){return currentNode;}public void currentNode(String node){currentNode=node;}public Map<String,Object> values(){return values;}}
