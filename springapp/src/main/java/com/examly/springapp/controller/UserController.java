package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Pet;
import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/api/user")
    public User addUser(@RequestBody User user){
        return userService.addUser(user);
    }

    @GetMapping("/api/user")
    public List<User> getuUser(){
        return userService.getUsers();
    }

    // @GetMapping("/api/pets/paginated")
    // public Page<Pet> getPetsPaginated(
    //         @RequestParam(defaultValue = "") String name,
    //         @RequestParam(defaultValue = "") String species,
    //         @RequestParam(defaultValue = "0") int page,
    //         @RequestParam(defaultValue = "5") int size,
    //         @RequestParam(defaultValue = "id") String sortBy,
    //         @RequestParam(defaultValue = "asc") String sortDir
    // ) {
    //     Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending()
    //                                                 : Sort.by(sortBy).descending();
    //     Pageable pageable = PageRequest.of(page, size, sort);
    //     return ps.getPets(name, species, pageable);
    // }

}
