package com.udacity.jdnd.course3.critter.data;

import com.udacity.jdnd.course3.critter.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Data access for Pet entities. Looking pets up by owner stays here, in the Pet
 * repository, because the method returns Pets, rather than living on the
 * Customer side and reaching across into another entity.
 */
public interface PetRepository extends JpaRepository<Pet, Long> {

    List<Pet> findByOwnerId(long ownerId);
}
