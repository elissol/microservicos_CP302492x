package com.mensageria.user.services;

import com.mensageria.user.models.UserModel;
import com.mensageria.user.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

@Service

public class UserService {
    final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Transactional

    public UserModel save(UserModel userModel){
        return userRepository.save(userModel);
    }
}
