package com.udacity.jdnd.course3.critter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Boots the Critter Chronologer service. Spring scans this package and the
 * packages beneath it for controllers, services and repositories.
 */
@SpringBootApplication
public class CritterApplication {

    public static void main(String[] args) {
        SpringApplication.run(CritterApplication.class, args);
    }
}
