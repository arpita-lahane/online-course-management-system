package com.arpitaandjava.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.arpitaandjava.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Integer>{

	boolean existsByEmail(String email);

	Optional<User> findById(Long id);
	

}
