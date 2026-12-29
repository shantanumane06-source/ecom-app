package com.app.ecom_application;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepo userRepo;

    //private List<User> usersList = new ArrayList<>();
    //private Long nextId = 1L;
    
    public List<User>getAllUsers() {
        return userRepo.findAll();
    }

    public void addUser(User user) {
        userRepo.save(user);    
    }
    public Optional<User> getUserById(Long id){
        return userRepo.findById(id);
        }
    public String updateUser(Long id,User user){
        return userRepo.findById(id)
                .map(existingUser->{
                    existingUser.setFirstName(user.getFirstName());
                    existingUser.setLastName(user.getLastName());
                    userRepo.save(existingUser);
                    return "User updated successfully";
                })
                .orElse("User not found");
    }
}
