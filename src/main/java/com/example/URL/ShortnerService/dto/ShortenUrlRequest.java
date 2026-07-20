package com.example.URL.ShortnerService.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record ShortenUrlRequest(
		@NotBlank
		@URL
		String url
) {
}
