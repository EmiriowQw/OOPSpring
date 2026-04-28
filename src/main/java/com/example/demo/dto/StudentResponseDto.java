package com.example.demo.dto;

import java.time.Instant;

public record StudentResponseDto(
		Long id,
		String firstName,
		String lastName,
		String email,
		Instant createdAt
) {
}

