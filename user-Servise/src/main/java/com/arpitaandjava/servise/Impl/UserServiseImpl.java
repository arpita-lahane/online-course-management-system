package com.arpitaandjava.servise.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arpitaandjava.entity.User;
import com.arpitaandjava.repository.UserRepository;
import com.arpitaandjava.servise.UserServise;

@Service
public class UserServiseImpl implements UserServise{

	 @Autowired
	    private UserRepository repo;

	    @Override
	    public User registerUser(User user) {
	        if (repo.existsByEmail(user.getEmail())) {
	            throw new RuntimeException("Email already exists");
	        }
	        return repo.save(user);
	    }

	    @Override
	    public User getUser(Long id) {
	        return repo.findById(id)
	                .orElseThrow(() -> new RuntimeException("User not found"));
	    }

	    @Override
	    public List<User> getAllUsers() {
	        return repo.findAll();
	    }
}
