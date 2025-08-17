package com.Mars.Mars.DTO;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MarsResponseDTO<T> {
    private boolean isSuccess;
    private String message;
    private T data;

    //Constructors
    public MarsResponseDTO(boolean isSuccess, String message) {
        this.isSuccess = isSuccess;
        this.message = message;
    }

    public static <T> MarsResponseDTO<T> failure(String message) {
        return new MarsResponseDTO<>(false, message);
    }
}
