package com.udacity.jdnd.course3.critter.data;

import com.udacity.jdnd.course3.critter.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Data access for Schedule entities. Each finder walks the relationships from a
 * schedule out to its employees or pets (and, for the customer lookup, on to the
 * pet's owner) in a single query. Results are ordered by schedule id so callers
 * always see them in the order the schedules were created.
 */
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    List<Schedule> findByEmployees_IdOrderById(long employeeId);

    List<Schedule> findByPets_IdOrderById(long petId);

    // Distinct guards against a schedule showing up more than once when the
    // customer owns several pets that are all part of the same schedule.
    List<Schedule> findDistinctByPets_Owner_IdOrderById(long ownerId);
}
