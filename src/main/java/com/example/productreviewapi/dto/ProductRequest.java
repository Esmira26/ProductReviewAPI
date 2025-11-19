package com.example.productreviewapi.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductRequest {

    @NotBlank(message = "Məhsul adı boş ola bilməz")
    @Size(min = 2, max = 100, message = "Ad 2 ilə 100 simvol arasında olmalıdır")
    private String name;

    @NotBlank(message = "Təsvir adı boş ola bilməz")
    @Size(max = 500, message = "Təsvir 500 simvoldan uzun ola bilməz")
    private String description;

    @NotNull(message = "Qiymət boş ola bilməz")
    @PositiveOrZero(message = "Qiymət mənfi ola bilməz")
    private Double price;

    @NotBlank(message = "Kateqoriya göstərilməlidir")
    private String category;

    @Min(value = 0, message = "Stok miqdarı mənfi ola bilməz")
    @Positive(message = "Stock mənfi ola bilməz")
    private int stock;

    @NotNull(message = "Düzgün daxil edin (true/false)")
    private boolean isActive = true;
}
