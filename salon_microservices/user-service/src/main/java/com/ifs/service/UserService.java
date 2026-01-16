package com.ifs.service;

import com.ifs.exception.UserException;
import com.ifs.model.User;

import java.util.List;

public interface UserService {

    User createUser(User user);
    User getUserById(Long id) throws UserException;
    List<User> getUsers();
    void deleteUser(Long id ) throws UserException;
    User updateUser(Long id, User user) throws UserException;
    List<User> getAllUsers();
}
