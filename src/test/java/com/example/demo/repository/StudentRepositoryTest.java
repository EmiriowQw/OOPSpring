package com.example.demo.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.demo.entity.Student;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@EnabledIfEnvironmentVariable(named = "OOP_IT_ENABLED", matches = "(?i)true")
class StudentRepositoryTest {
	@DynamicPropertySource
	static void datasourceProps(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url",
				() -> System.getenv().getOrDefault("OOP_DB_URL", "jdbc:postgresql://localhost:5432/oop_spring_db"));
		registry.add("spring.datasource.username",
				() -> System.getenv().getOrDefault("OOP_DB_USERNAME", "oop_app_user"));
		registry.add("spring.datasource.password",
				() -> System.getenv().getOrDefault("OOP_DB_PASSWORD", "SecurePass123!"));
		registry.add("spring.datasource.driver-class-name", () -> "org.postgresql.Driver");
		registry.add("spring.jpa.hibernate.ddl-auto", () -> "update");
	}

	@Autowired
	private StudentRepository studentRepository;

	@Test
	void shouldSaveAndRetrieveStudent() {
		Student student = new Student();
		student.setFirstName("Ada");
		student.setLastName("Lovelace");
		student.setEmail("ada@example.com");

		Student saved = studentRepository.save(student);

		assertThat(saved.getId()).isNotNull();
		assertThat(studentRepository.findById(saved.getId())).isPresent();
	}

	@Test
	void shouldCheckEmailExists() {
		Student student = new Student();
		student.setFirstName("Grace");
		student.setLastName("Hopper");
		student.setEmail("grace@example.com");
		studentRepository.save(student);

		assertThat(studentRepository.existsByEmailIgnoreCase("GRACE@EXAMPLE.COM")).isTrue();
		assertThat(studentRepository.existsByEmailIgnoreCase("missing@example.com")).isFalse();
	}
}

