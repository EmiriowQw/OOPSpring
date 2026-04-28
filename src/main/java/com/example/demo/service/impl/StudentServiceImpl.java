package com.example.demo.service.impl;

import com.example.demo.dto.StudentRequestDto;
import com.example.demo.dto.StudentResponseDto;
import com.example.demo.entity.Student;
import com.example.demo.exception.ConflictException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentServiceImpl implements StudentService {
	private final StudentRepository studentRepository;

	public StudentServiceImpl(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	@Override
	@Transactional
	public StudentResponseDto create(StudentRequestDto request) {
		if (studentRepository.existsByEmailIgnoreCase(request.email())) {
			throw new ConflictException("Student with this email already exists");
		}

		Student student = new Student();
		student.setFirstName(request.firstName());
		student.setLastName(request.lastName());
		student.setEmail(request.email());

		Student saved = studentRepository.save(student);
		return toResponse(saved);
	}

	@Override
	@Transactional(readOnly = true)
	public StudentResponseDto getById(long id) {
		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found: id=" + id));
		return toResponse(student);
	}

	private static StudentResponseDto toResponse(Student student) {
		return new StudentResponseDto(
				student.getId(),
				student.getFirstName(),
				student.getLastName(),
				student.getEmail(),
				student.getCreatedAt()
		);
	}
}

