package com.codejudge.onlinejudge.service;

import com.codejudge.onlinejudge.dto.RegisterRequest;
import com.codejudge.onlinejudge.entity.User;

public interface UserService {
	User registerUser(RegisterRequest request);

}
