package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.data.EmployeeRepository;
import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Business logic for employees, including the availability search. The search
 * is split between the two layers on purpose: the repository fetches everyone
 * free on the requested day, and the skill check (a piece of business logic)
 * happens here in the service.
 */
@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee getEmployee(long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new NotFoundException("Employee " + employeeId + " was not found"));
    }

    public void setAvailability(Set<java.time.DayOfWeek> daysAvailable, long employeeId) {
        Employee employee = getEmployee(employeeId);
        employee.setDaysAvailable(daysAvailable);
        employeeRepository.save(employee);
    }

    /**
     * Returns the employees who work on the given date and hold every skill the
     * job calls for. An employee with extra skills still qualifies; one missing
     * even a single required skill does not.
     */
    public List<Employee> findEmployeesForService(Set<EmployeeSkill> skills, LocalDate date) {
        return employeeRepository.findByDayAvailable(date.getDayOfWeek()).stream()
                .filter(employee -> employee.getSkills() != null
                        && employee.getSkills().containsAll(skills))
                .collect(Collectors.toList());
    }
}
