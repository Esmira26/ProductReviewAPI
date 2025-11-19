package com.example.productreviewapi.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ReviewRequest {

    @Column(name = "rating", nullable = false)
    @NotNull(message = "Reytinq boş ola bilməz.")
    @Min(value = 1, message = "Reytinq minimum 1 ola bilər.")
    @Max(value = 5, message = "Reytinq maksimum 5 ola bilər.")
    private Integer rating;

    @Column(name = "comment", length = 500)
    @Size(max = 500, message = "Şərh 500 simvoldan uzun ola bilməz.")
    private String comment;

    @Column(name = "productId")
    @NotNull(message = "Məhsul id-si boş ola bilməz")
    private Long productId;
}
