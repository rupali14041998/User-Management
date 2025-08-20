package com.petworld.common;

import com.petworld.model.Role;
import com.petworld.model.User;
import com.petworld.request.UserRequest;
import com.petworld.util.UserManagementConstant;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

public class UserRequestBuilder {

    public static User copyResourceObject(UserRequest userRequest, Set<Role> roles) {
        var user = new User();
        user.setUserRef(UUID.randomUUID().toString().substring(0,8));
        user.setDeleted(false);
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());
        user.setUsername(userRequest.getUsername());
        user.setIsVerified(UserManagementConstant.NOT_VERIFIED.getValue());
        user.setPhone(userRequest.getPhone());
        user.setStatus(UserManagementConstant.ACTIVE.getValue());
        user.setRoles(roles);
        user.setCreatedDate(LocalDateTime.now());
        user.setUpdatedDate(LocalDateTime.now());
        return user;
    }
}
