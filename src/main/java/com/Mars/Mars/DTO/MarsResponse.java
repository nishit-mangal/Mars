package com.Mars.Mars.DTO;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MarsResponse<T> {
    private boolean isSuccess;
    private String message;
    private T data;

    //Constructors
    public MarsResponse(boolean isSuccess, String message) {
        this.isSuccess = isSuccess;
        this.message = message;
    }

    public static <T> MarsResponse<T> failure(String message) {
        return new MarsResponse<>(false, message);
    }
}
