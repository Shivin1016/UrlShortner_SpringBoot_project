package com.example.URL.ShortnerService.service;

import com.example.URL.ShortnerService.entity.ShortUrl;
import com.example.URL.ShortnerService.repository.ShortUrlRepository;
import com.example.URL.ShortnerService.util.ShortCodeGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class UrlShortenerService {

	private static final int MAX_COLLISION_RETRIES = 10;

	private final ShortUrlRepository shortUrlRepository;
	private final ShortCodeGenerator shortCodeGenerator;

	public UrlShortenerService(ShortUrlRepository shortUrlRepository, ShortCodeGenerator shortCodeGenerator) {
		this.shortUrlRepository = shortUrlRepository;
		this.shortCodeGenerator = shortCodeGenerator;
	}

	public ShortUrl createShortUrl(String originalUrl) {
		return shortUrlRepository.findByOriginalUrl(originalUrl)
				.orElseGet(() -> saveNewShortUrl(originalUrl));
	}

	@Transactional(readOnly = true)
	public Optional<String> getOriginalUrl(String shortCode) {
		return shortUrlRepository.findByShortCode(shortCode)
				.map(ShortUrl::getOriginalUrl);
	}

	private ShortUrl saveNewShortUrl(String originalUrl) {
		ShortUrl shortUrl = new ShortUrl();
		shortUrl.setOriginalUrl(originalUrl);
		shortUrl.setShortCode(generateUniqueShortCode());
		return shortUrlRepository.save(shortUrl);
	}

	private String generateUniqueShortCode() {
		for (int attempt = 0; attempt < MAX_COLLISION_RETRIES; attempt++) {
			String code = shortCodeGenerator.generate();
			if (shortUrlRepository.findByShortCode(code).isEmpty()) {
				return code;
			}
		}
		throw new IllegalStateException("Unable to generate unique short code after " + MAX_COLLISION_RETRIES + " attempts");
	}
}
