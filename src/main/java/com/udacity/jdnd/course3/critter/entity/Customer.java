package com.udacity.jdnd.course3.critter.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.util.List;

/**
 * A customer is one of the two kinds of user in the system. Rather than using
 * inheritance to share fields with Employee, Customer and Employee are kept as
 * separate entities (composition over inheritance) because the two have very
 * little in common: a customer owns pets and has a phone number, while an
 * employee has skills and a weekly availability. Two plain tables are simpler
 * to reason about and query than a single inheritance hierarchy here.
 *
 * The link to Pet is the inverse side of the relationship. Pet owns the foreign
 * key, so this collection is mapped by the "owner" field on Pet.
 */
@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    private String phoneNumber;

    @Column(length = 1000)
    private String notes;

    @OneToMany(mappedBy = "owner")
    private List<Pet> pets;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}
