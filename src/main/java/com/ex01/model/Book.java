package com.ex01.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Book {

    private Long id;

    @NotBlank(message = "Title không được để trống")
    private String title;

    @NotBlank(message = "Author không được để trống")
    private String author;

    @NotNull(message = "Price không được để trống")
    @Min(value = 0, message = "Price phải >= 0")
    private Double price;
}