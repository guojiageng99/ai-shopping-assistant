package cn.net.susan.sra.domain;

public record OperationResult(boolean success, String code, String message) {
    public static OperationResult ok(String message) { return new OperationResult(true, "OK", message); }
    public static OperationResult fail(String code, String message) { return new OperationResult(false, code, message); }
}
