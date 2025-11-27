package com.example.gameproject.service;

import com.example.gameproject.model.User;

import java.util.List;


public interface UserService {


    User saveUser(User user);


    User getUser(String username);


    List<User> getUsers();
}