package com.mensageria.user.controllers;

import com.mensageria.user.dtos.UserRecordDTO;
import com.mensageria.user.models.UserModel;
import com.mensageria.user.repositories.UserRepository;
import com.mensageria.user.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.util.BeanUtil;

@RestController

public class UserController {

        final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users")
        public ResponseEntity<UserModel> saveUser(@RequestBody @Valid UserRecordDTO userRecordDto){
                var userModel = new UserModel();
            BeanUtils.copyProperties(userRecordDto,userModel);

            return ResponseEntity.status(HttpStatus.CREATED).body(userService.save(userModel));
        }



}
