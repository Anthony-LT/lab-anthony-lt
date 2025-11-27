package com.example.gameproject.service;

import com.example.gameproject.model.Role;

public interface RoleService {
    Role save(Role role);
    void addRoleToUser(String username, String roleName);
}

