package com.example.EntityRelationalMapping.Controllers;

import com.example.EntityRelationalMapping.Models.User;
import com.example.EntityRelationalMapping.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    UserService service;
    @PostMapping("/add")
    public User addUser(@RequestBody  User user){
       return service.createUser(user);
    }

    @GetMapping("/getall")
    public List<User> getAll(){
        return service.getUser();
    }
    @GetMapping("/page")
    public Iterable<User> getUserperPage(@RequestParam int page,@RequestParam int size){
       return service.getPage(page,size);
    }

    @GetMapping("/getbystatus")
    public List<User> getUserbyStatus(@RequestParam String userStatus){
        return  service.getByStatus(userStatus);
    }

    @GetMapping("/orderbyname")
    public List<User> orderUserList(String status){
        return service.orderNamesbyStatus(status);
    }



}
