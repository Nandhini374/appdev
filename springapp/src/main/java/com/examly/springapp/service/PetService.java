package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Pet;
import com.examly.springapp.repository.PetRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


@Service
public class PetService {

      @Autowired
    PetRepository petrepository;
    
     public Pet createPet(Pet pet){
        return petrepository.save(pet);
     }

     public List<Pet> getAllPets() {
      return petrepository.findAll();
     }

     public Optional<Pet> getPetById(Long id) {
      return petrepository.findById(id);
     }

     /* 
     public String deleteId(Long id) {
      if(petrepository.existsById(id)){
         petrepository.deleteById(id);
         return "Data Deleted Successfully";
      }
      else{
         return "Data not found";
      }
   }

   public String updateId(Long id,Pet pet){

     if(petrepository.existsById(id)){
      petrepository.save(pet);
      return "Data updated successfully";
     }
     else{
      return "Data not found";
     }


   }*/
    
   public Page<Pet> getPets(String name, String species, Pageable pageable) {
    
      if (!name.isEmpty() && !species.isEmpty()) {
          return petrepository.findByNameContainingIgnoreCaseAndSpeciesContainingIgnoreCase(name, species, pageable);
      } else if (!name.isEmpty()) {
          return petrepository.findByNameContainingIgnoreCase(name, pageable);
      } else if (!species.isEmpty()) {
          return petrepository.findBySpeciesContainingIgnoreCase(species, pageable);
      } else {
          return petrepository.findAll(pageable);
      }
  }


}
