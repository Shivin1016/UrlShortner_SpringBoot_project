package com.example.URL.ShortnerService.dto;

import java.time.LocalDateTime;

public record ShortenUrlResponse(
		String shortCode,
		String shortUrl,
		String originalUrl,
		LocalDateTime createdAt,
		LocalDateTime expiresAt
) {
}
