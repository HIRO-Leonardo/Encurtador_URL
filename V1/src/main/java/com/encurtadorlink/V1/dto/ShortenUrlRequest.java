package com.encurtadorlink.V1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.URL;

public record ShortenUrlRequest(@NotBlank(message = "...")
                                @URL(protocol = "https", message = "URL inválida")
                                String url) {
}
