package com.dhanush.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dhanush.repository.UserRepository;
import com.dhanush.model.User;

@Service
public class UserService {

        private UserRepository userRepo;

        public  UserService(UserRepository userRepo) {
            this.userRepo = userRepo;
        }
    public User createUser(User user) {
        return userRepo.save(user);
    }

    public List<User> getAllUsers() {
            return userRepo.findAll();
    }

    public User getUserById(int id){
            return userRepo.findById(id)
                    .orElseThrow(()->new RuntimeException("User not Found"));
    }

    public User updateUser(int id, User updatedUser){
            User existing = userRepo.findById(id).orElseThrow(()-> new RuntimeException("User not Found"));

            existing.setFirstName(updatedUser.getFirstName());
            existing.setLastName(updatedUser.getLastName());
            existing.setPassword(updatedUser.getPassword());
            existing.setConfirmPassword(updatedUser.getConfirmPassword());
            existing.setPhoneNumber(updatedUser.getPhoneNumber());
            existing.setEmail(updatedUser.getEmail());

            return userRepo.save(existing);
    }

    public String deleteUser(int id){
            userRepo.deleteById(id);
            return " User deleted successfully!!";
    }

    public String deleteAll(){
            userRepo.deleteAll();
            return "All users deleted successfully!!";
    }
}
