package com.Mars.Mars.Controllers;

import com.Mars.Mars.Models.Users;
import com.Mars.Mars.Repositories.UsersRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UsersRepository usersRepository;

    public UserController(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
    }

    @GetMapping("/{id}")
    public String getUser(@PathVariable Long id) {
        System.out.println(id);
        Users user = usersRepository.findById(id).orElse(null);
        if(user==null)
            return "";
        return user.getName();
    }

    @PostMapping("/create")
    public void createUser(){

    }
}
