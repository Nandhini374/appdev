package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.RestController;
import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Pet;
import com.examly.springapp.service.PetService;
import org.springframework.data.domain.Pageable;


@RestController
public class PetController {

    @Autowired
    PetService petService;

    @GetMapping("/api/fetchstring")
    public String fetchString(){
        return "Welcome ALL";
    }

//expected response : 201 with created pet

    @PostMapping("/api/pets")
    public ResponseEntity<Pet> createPet(@RequestBody Pet pet){
    Pet createdPet = petService.createPet(pet);
    URI location = URI.create("/api/pets"+createdPet.getId());
    return ResponseEntity.created(location).body(createdPet);

    }

// @PostMapping
// public String register (@RequestBody UserEntity user){
//     petService.register(user);
//     return "User registered sucessfully";
// }

    @GetMapping("/api/pets")
    public List<Pet> getAllPets(){
        return petService.getAllPets();
    }

    @GetMapping("/api/pets/{id}")
    public ResponseEntity<?> getPetById(@PathVariable Long id){
        Optional<Pet> pet = petService.getPetById(id);
        if(pet.isPresent()){
            return ResponseEntity.ok(pet.get());
        }
        else{
            Map<String,String> error = new HashMap<>();
            error.put("message", "Pet with ID "+ id +" not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

        }

    }

    @GetMapping("/api/pets/paginated")
    public Page<Pet> getPetsPaginated(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "") String species,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending()
                                                    : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return petService.getPets(name, species, pageable);
    }
}


