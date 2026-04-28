package com.example.demo.service.impl;

import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
	private final UserRepository repo;

	public UserServiceImpl(UserRepository repo) {
		this.repo = repo;
	}

	@Override
	public User create(User user) {
		return repo.save(user);
	}

	@Override
	public List<User> getAll() {
		return repo.findAll();
	}

	@Override
	public User getById(Long id) {
		return repo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
	}

	@Override
	public User update(Long id, User details) {
		User u = getById(id);
		u.setName(details.getName());
		u.setEmail(details.getEmail());
		u.setAge(details.getAge());
		return repo.save(u);
	}

	@Override
	public void delete(Long id) {
		repo.delete(getById(id));
	}
}

