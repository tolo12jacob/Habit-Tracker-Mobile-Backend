package com.jacob.habittracker.controller;

import com.jacob.habittracker.dto.HabitRequest;
import com.jacob.habittracker.entity.Habit;
import com.jacob.habittracker.service.HabitLogService;
import com.jacob.habittracker.service.HabitService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habits")
public class HabitController {

    private final HabitService service;
    private final HabitLogService habitLogService;

    public HabitController(HabitService service, HabitLogService habitLogService) {
        this.service = service;
        this.habitLogService = habitLogService;
    }

    @PostMapping
    public Habit create(@RequestBody HabitRequest request, Authentication authentication){

        String email = authentication.getName();
        return service.createHabit(request,email);

    }

    @GetMapping
    public List<Habit> getAll(Authentication authentication){
        String email = authentication.getName();
        return service.getUserHabits(email);
    }


    @PutMapping("/{id}")
    public Habit update(@PathVariable Long id, @RequestBody HabitRequest request,Authentication authentication){

        String email = authentication.getName();
        return service.updateHabit(id,request,email);


    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id, Authentication authentication){

        String email = authentication.getName();
        return service.deleteHabit(id,email);



    }



}
