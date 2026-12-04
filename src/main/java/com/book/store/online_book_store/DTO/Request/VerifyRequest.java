package com.book.store.online_book_store.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VerifyRequest {

    @NotBlank
    @Pattern(regexp = "\\d{6}")
    private String otp;
}
