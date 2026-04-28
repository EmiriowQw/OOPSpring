package com.example.demo.service;

import com.example.demo.entity.User;
import java.util.List;

public interface UserService {
	User create(User user);

	List<User> getAll();

	User getById(Long id);

	User update(Long id, User details);

	void delete(Long id);
}

