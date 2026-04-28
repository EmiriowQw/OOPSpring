package com.example.demo.service;

import com.example.demo.dto.StudentRequestDto;
import com.example.demo.dto.StudentResponseDto;

public interface StudentService {
	StudentResponseDto create(StudentRequestDto request);

	StudentResponseDto getById(long id);
}

