package com.codejudge.onlinejudge.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codejudge.onlinejudge.dto.RegisterRequest;
import com.codejudge.onlinejudge.entity.User;
import com.codejudge.onlinejudge.repository.UserRepository;
import com.codejudge.onlinejudge.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerUser(RegisterRequest request) {

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole("USER");

        return userRepository.save(user);
    }
}