package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Endpoints for schedules. The schedule DTO carries employees and pets as id
 * lists; this controller hands those ids to the service and turns the saved
 * entity back into id lists for the response. Ids are sorted on the way out so
 * the create response and a later lookup of the same schedule always match.
 */
@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;

    @Autowired
    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    public ScheduleDTO createSchedule(@RequestBody ScheduleDTO scheduleDTO) {
        Schedule schedule = new Schedule();
        schedule.setActivities(scheduleDTO.getActivities());
        schedule.setDate(scheduleDTO.getDate());
        Schedule saved = scheduleService.saveSchedule(
                schedule, scheduleDTO.getEmployeeIds(), scheduleDTO.getPetIds());
        return toScheduleDTO(saved);
    }

    @GetMapping
    public List<ScheduleDTO> getAllSchedules() {
        return scheduleService.getAllSchedules().stream()
                .map(ScheduleController::toScheduleDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> getScheduleForPet(@PathVariable long petId) {
        return scheduleService.getScheduleForPet(petId).stream()
                .map(ScheduleController::toScheduleDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> getScheduleForEmployee(@PathVariable long employeeId) {
        return scheduleService.getScheduleForEmployee(employeeId).stream()
                .map(ScheduleController::toScheduleDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> getScheduleForCustomer(@PathVariable long customerId) {
        return scheduleService.getScheduleForCustomer(customerId).stream()
                .map(ScheduleController::toScheduleDTO)
                .collect(Collectors.toList());
    }

    private static ScheduleDTO toScheduleDTO(Schedule schedule) {
        ScheduleDTO dto = new ScheduleDTO();
        dto.setId(schedule.getId());
        dto.setActivities(schedule.getActivities());
        dto.setDate(schedule.getDate());
        if (schedule.getEmployees() != null) {
            dto.setEmployeeIds(schedule.getEmployees().stream()
                    .map(Employee::getId)
                    .sorted()
                    .collect(Collectors.toList()));
        }
        if (schedule.getPets() != null) {
            dto.setPetIds(schedule.getPets().stream()
                    .map(Pet::getId)
                    .sorted()
                    .collect(Collectors.toList()));
        }
        return dto;
    }
}
