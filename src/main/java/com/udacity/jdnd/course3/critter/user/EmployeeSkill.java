package com.udacity.jdnd.course3.critter.user;

/**
 * The set of services an employee can perform for a pet. Using an enum here
 * keeps the list of valid skills fixed and lets the compiler catch typos that
 * a plain String would let through.
 */
public enum EmployeeSkill {
    PETTING, WALKING, FEEDING, MEDICATING, SHAVING
}
