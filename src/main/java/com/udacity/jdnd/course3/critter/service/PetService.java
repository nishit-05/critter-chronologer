package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.data.CustomerRepository;
import com.udacity.jdnd.course3.critter.data.PetRepository;
import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Pet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Business logic for pets. Saving a pet is the step that also links it to its
 * owner, keeping both sides of the customer to pet relationship in agreement so
 * a later read of the customer sees the new pet.
 */
@Service
@Transactional
public class PetService {

    private final PetRepository petRepository;
    private final CustomerRepository customerRepository;

    @Autowired
    public PetService(PetRepository petRepository, CustomerRepository customerRepository) {
        this.petRepository = petRepository;
        this.customerRepository = customerRepository;
    }

    public Pet savePet(Pet pet, long ownerId) {
        Customer owner = customerRepository.findById(ownerId)
                .orElseThrow(() -> new NotFoundException("Customer " + ownerId + " was not found"));

        pet.setOwner(owner);
        Pet savedPet = petRepository.save(pet);

        // Keep the owning customer's pet list in step with the new pet so a read
        // of the customer in the same transaction reflects the change.
        List<Pet> ownerPets = owner.getPets();
        if (ownerPets == null) {
            ownerPets = new ArrayList<>();
            owner.setPets(ownerPets);
        }
        ownerPets.add(savedPet);
        customerRepository.save(owner);

        return savedPet;
    }

    public Pet getPet(long petId) {
        return petRepository.findById(petId)
                .orElseThrow(() -> new NotFoundException("Pet " + petId + " was not found"));
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public List<Pet> getPetsByOwner(long ownerId) {
        return petRepository.findByOwnerId(ownerId);
    }
}
