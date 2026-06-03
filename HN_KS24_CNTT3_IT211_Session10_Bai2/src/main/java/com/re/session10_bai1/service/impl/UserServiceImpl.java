package com.re.session10_bai1.service.impl;

import com.re.session10_bai1.model.entity.User;
import com.re.session10_bai1.repository.UserRepository;
import com.re.session10_bai1.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
}
