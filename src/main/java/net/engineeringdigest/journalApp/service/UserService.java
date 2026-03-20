package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.model.User;

import net.engineeringdigest.journalApp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public void saveUser(User user) {

        userRepo.save(user);
    }

    public List<User> getAll() {
        return userRepo.findAll();

    }

    public User getById(String id) {
        return userRepo.findById(id).orElse(null);


    }
    public User findByName(String userName){
        return userRepo.findByUserName(userName);
    }

    public void deleteById(String id) {
        userRepo.deleteById(id);
    }

    public void updateByID(String id, User newUser) {
        User old = userRepo.findById(id).orElse(null);
        if (old != null) {
            old.setUserName(newUser.getUserName() != null && !newUser.getUserName().equals("") ? newUser.getUserName() : old.getUserName());
            old.setPassword(newUser.getPassword() != null && !newUser.getPassword().equals("") ? newUser.getPassword() : old.getPassword());
            userRepo.save(old);
        }

    }

}
