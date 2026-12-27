package ir.fava.enterprisedigitalworkplace.module.common;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ApiResponse<T> {

    private ApiResponseStatus status;

    private String message;

    private Integer messageCode;

    private T body;

    public static ApiResponse success(Object t) {
        return new ApiResponse().setStatus(ApiResponseStatus.SUCCESS).setBody(t);
    }

    public static ApiResponse success() {
        return new ApiResponse().setStatus(ApiResponseStatus.SUCCESS);
    }

    public static ApiResponse error() {
        return new ApiResponse().setStatus(ApiResponseStatus.ERROR);
    }

    public static ApiResponse error(String message) {
        return new ApiResponse().setStatus(ApiResponseStatus.ERROR).setMessage(message);
    }

    public enum ApiResponseStatus {
        SUCCESS,
        ERROR;
    }
}
