package com.udacity.jdnd.course3.critter.data;

import com.udacity.jdnd.course3.critter.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.DayOfWeek;
import java.util.List;

/**
 * Data access for Employee entities. The query returns every employee who is
 * marked available on a given day of the week; the service layer then narrows
 * that list down to the ones who hold the required skills. Membership in the
 * daysAvailable element collection is expressed with MEMBER OF so the intent is
 * clear and not left to query derivation.
 */
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT e FROM Employee e WHERE :day MEMBER OF e.daysAvailable")
    List<Employee> findByDayAvailable(@Param("day") DayOfWeek day);
}
