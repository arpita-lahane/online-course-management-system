package com.arpitaandjava.servise;

import java.util.List;

import com.arpitaandjava.entity.User;

public interface UserServise {
	User registerUser(User user);
    User getUser(Long id);
    List<User> getAllUsers();

}
