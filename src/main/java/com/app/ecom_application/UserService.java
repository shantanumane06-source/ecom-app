package com.app.ecom_application;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private List<User> usersList = new ArrayList<>();
    private Long nextId = 1L;
    
    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity<>(usersList, HttpStatus.OK);
    }

    public List<User> addUser(User user) {
        user.setId(nextId++);
        usersList.add(user);
        return usersList;
    }
    public User getUserById(Long id){
        for(User user: usersList){
            if(user.getId().equals(id)){
                return user;
            }
        }
        return null;
    }
}
