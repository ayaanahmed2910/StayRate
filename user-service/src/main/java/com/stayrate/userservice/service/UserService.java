package com.stayrate.userservice.service;

import com.stayrate.userservice.entity.User;

import java.util.List;

public interface UserService {

    // User  Operation

    // Create
    User saveUser(User user);

    //get all User
    List<User> getAllUser();

    // get single user og given userId

    User  getUser(String userId);

    User  deleteUser(User userId);

    User updateUser(User UserId);



}
