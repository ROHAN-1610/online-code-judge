package com.codejudge.onlinejudge.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codejudge.onlinejudge.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	Optional<User> findByEmail(String email);
}
