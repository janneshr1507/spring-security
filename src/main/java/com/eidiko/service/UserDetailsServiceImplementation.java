package com.eidiko.service;

import com.eidiko.entity.UserEntity;
import com.eidiko.repository.UserEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImplementation implements UserDetailsService {
    private final UserEntityRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserEntity> optionalUserEntity = userRepo.findByUsername(username);
        if (optionalUserEntity.isEmpty()) throw new UsernameNotFoundException("User Not Found");
        UserEntity user =  optionalUserEntity.get();
        return User.withUsername(user.getUsername()).password(user.getPassword()).roles("USER").build();
    }
}
