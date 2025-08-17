package com.Mars.Mars.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class NotesRequest {
    @NotBlank(message="Notes can not be empty.")
    String content;
    @NotNull(message="Note date is required.")
    LocalDate date;
}