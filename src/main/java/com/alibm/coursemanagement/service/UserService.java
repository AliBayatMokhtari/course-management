package com.alibm.coursemanagement.service;

import com.alibm.coursemanagement.dto.auth.LoginRequestDto;
import com.alibm.coursemanagement.dto.auth.RegisterUserRequestDto;
import com.alibm.coursemanagement.exception.InvalidCredentialException;
import com.alibm.coursemanagement.model.User;
import com.alibm.coursemanagement.model.UserRole;
import com.alibm.coursemanagement.repository.UserRepository;
import com.alibm.coursemanagement.exception.EmailAlreadyRegisteredException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void ensureEmailAvailable(String email) {
       boolean existsByEmail = userRepository.existsByEmail(email);

       if (existsByEmail) {
            throw new EmailAlreadyRegisteredException();
       }
    }

    public User registerUser(RegisterUserRequestDto request) {
        ensureEmailAvailable(request.email());

        User user = User.builder()
                .email(request.email())
                .passwordHash(passwordEncoder.encode(request.password()))
                .firstName(request.firstName())
                .lastName(request.lastName())
                .role(UserRole.STUDENT)
                .build();

        return userRepository.save(user);
    }

    public User authenticateUser(LoginRequestDto request) {
        Optional<User> foundUser = userRepository.findByEmail(request.email());

        User user = foundUser.orElseThrow(InvalidCredentialException::new);

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new InvalidCredentialException();
        }

        return user;
    }
}
