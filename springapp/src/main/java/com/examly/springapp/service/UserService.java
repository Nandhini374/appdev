package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;

@Service
public class UserService {
    
    @Autowired
    UserRepository userRepository;
    
    @Autowired
    PasswordEncoder password;

    public User addUser(User user) {
        user.setPassword((password.encode(user.getPassword())));
        return userRepository.save(user);
    }
    public List<User> getUsers() {
        return userRepository.findAll();
    }
    
    // public Page<Pet> getPets(String name, String species, Pageable pageable) {
    //     if (!name.isEmpty() && !species.isEmpty()) {
    //         return petRepository.findByNameContainingIgnoreCaseAndSpeciesContainingIgnoreCase(name, species, pageable);
    //     } else if (!name.isEmpty()) {
    //         return petRepository.findByNameContainingIgnoreCase(name, pageable);
    //     } else if (!species.isEmpty()) {
    //         return petRepository.findBySpeciesContainingIgnoreCase(species, pageable);
    //     } else {
    //         return petRepository.findAll(pageable);
    //     }
    // }

}
