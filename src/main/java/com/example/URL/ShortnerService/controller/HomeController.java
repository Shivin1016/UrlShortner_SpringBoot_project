package com.example.URL.ShortnerService.controller;

import com.example.URL.ShortnerService.dto.ShortenUrlRequest;
import com.example.URL.ShortnerService.dto.ShortenUrlResponse;
import com.example.URL.ShortnerService.entity.ShortUrl;
import com.example.URL.ShortnerService.service.UrlShortenerService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Controller
public class HomeController {

	private final UrlShortenerService urlShortenerService;

	public HomeController(UrlShortenerService urlShortenerService) {
		this.urlShortenerService = urlShortenerService;
	}

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("shortenUrlRequest", new ShortenUrlRequest(""));
		return "index";
	}

	@PostMapping("/shorten")
	public String shorten(@Valid @ModelAttribute("shortenUrlRequest") ShortenUrlRequest request,
			BindingResult bindingResult,
			Model model,
			HttpServletRequest httpServletRequest) {
		if (bindingResult.hasErrors()) {
			return "index";
		}

		ShortUrl shortUrl = urlShortenerService.createShortUrl(request.url());
		model.addAttribute("response", toResponse(shortUrl, httpServletRequest));
		return "result";
	}

	@GetMapping("/{shortCode:[0-9a-zA-Z]{6}}")
	public String redirect(@PathVariable String shortCode) {
		return urlShortenerService.getOriginalUrl(shortCode)
				.map(originalUrl -> "redirect:" + originalUrl)
				.orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Short URL not found"));
	}

	private ShortenUrlResponse toResponse(ShortUrl shortUrl, HttpServletRequest request) {
		String baseUrl = request.getRequestURL().substring(0, request.getRequestURL().length() - request.getRequestURI().length());
		return new ShortenUrlResponse(
				shortUrl.getShortCode(),
				baseUrl + "/" + shortUrl.getShortCode(),
				shortUrl.getOriginalUrl(),
				shortUrl.getCreatedAt(),
				shortUrl.getExpiresAt()
		);
	}
}
