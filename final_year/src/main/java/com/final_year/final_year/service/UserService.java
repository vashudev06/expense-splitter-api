package com.final_year.final_year.service;

import com.final_year.final_year.entity.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User readUser(long id);
    String updateUser(long id,User user);
    boolean deleteUser(long id);
    List<User> readAllUser();
}
