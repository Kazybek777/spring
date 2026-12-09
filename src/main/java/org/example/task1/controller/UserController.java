package org.example.task1.controller;

import org.example.task1.entity.User;
import org.example.task1.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;


    public UserController(UserService service) {
        this.service = service;
    }
    
    @PostMapping
    public User create(@RequestBody User user) {
        return service.create(user);

    }
    @GetMapping
    public List<User>  getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable long id){
        return service.getById(id);
    }
    @DeleteMapping("/{id}")
    public void  delete(@PathVariable Long id){
         service.delete(id);
    }


}
