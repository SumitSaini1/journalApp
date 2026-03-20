package net.engineeringdigest.journalApp.controller;
import net.engineeringdigest.journalApp.model.User;


import net.engineeringdigest.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService services;

    @GetMapping("/showAll/user")
    public ResponseEntity<List<User>> getAll(){
        List<User> entries=services.getAll();
        if(entries.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(entries,HttpStatus.OK);


    }

    @PostMapping("/add")
    public ResponseEntity<String> addUser(@RequestBody User user){
        services.saveUser(user);
        return new ResponseEntity<>(" User Created Successfully", HttpStatus.CREATED);


    }
    @GetMapping("/id/{id}")
    public ResponseEntity<User> getById(@PathVariable String id){

        User user = services.getById(id);

        if(user != null){
            return new ResponseEntity<>(user, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteByID(@PathVariable String id){
        services.deleteById(id);
        return new ResponseEntity<>("Deleted User By Id "+ id  , HttpStatus.OK);

    }
    @PutMapping("/update/{id}")
    public  ResponseEntity<String> updateById(@PathVariable String id,@RequestBody User newuser){
        services.updateByID(id,newuser);
        return new ResponseEntity<>("Updated user with ID: " + id, HttpStatus.OK);

    }



}
