package com.eidiko.service;

import com.eidiko.entity.UserEntity;
import com.eidiko.repository.UserEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserEntityService {
    private final UserEntityRepository userEntityRepo;
    private final PasswordEncoder passwordEncoder;

    public UserEntity createUserEntity(UserEntity user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        System.out.println(user.toString());
        return userEntityRepo.save(user);
    }

    public UserEntity fetchUserEntityDetails(String username) {
        Optional<UserEntity> optionalUserEntity = userEntityRepo.findByUsername(username);
        if (optionalUserEntity.isEmpty()) throw new UsernameNotFoundException("User not found");
        return optionalUserEntity.get();
    }
}
