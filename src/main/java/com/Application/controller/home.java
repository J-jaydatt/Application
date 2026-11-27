package com.Application.controller;

import com.Application.Model.User;
import com.Application.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class home {

    @Autowired
    UserRepo userRepo;

    com.Application.Model.User user;

    @GetMapping("/")
    public String Homepage()
    {
        return "Home";
    }

    @PostMapping("/submit")
    public String submit(
            @RequestParam String name,
            @RequestParam Long mob) {

        User user = new User();

        user.setName(name);
        user.setMob(mob);

        // Save data into PostgreSQL

        userRepo.save(user);
        System.out.println("Name: " + name);
        System.out.println("Mobile: " + mob);

        return "success";
    }

    @GetMapping("/users")
    public String getUsers(Model model) {

        List<User> users = userRepo.findAll();

        model.addAttribute("users", users);

        return "users";
    }

}
