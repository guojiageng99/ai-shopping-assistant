package cn.net.susan.sra.domain;
public record ApiResponse<T>(boolean success,String code,String message,T data){public static <T> ApiResponse<T> ok(T data,String message){return new ApiResponse<>(true,"OK",message,data);}public static <T> ApiResponse<T> fail(String code,String message){return new ApiResponse<>(false,code,message,null);}}
