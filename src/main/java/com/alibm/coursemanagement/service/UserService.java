package com.alibm.coursemanagement.service;

import com.alibm.coursemanagement.repository.UserRepository;
import com.alibm.coursemanagement.exception.EmailAlreadyRegisteredException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void ensureEmailAvailable(String email) {
       boolean existsByEmail = userRepository.existsByEmail(email);

       if (existsByEmail) {
            throw new EmailAlreadyRegisteredException();
       }
    }
}
