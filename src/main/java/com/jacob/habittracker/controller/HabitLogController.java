package com.jacob.habittracker.controller;


import com.jacob.habittracker.entity.HabitLog;
import com.jacob.habittracker.service.HabitLogService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/habits")
public class HabitLogController {

    private final HabitLogService habitLogService;

    public HabitLogController(HabitLogService habitLogService) {
        this.habitLogService = habitLogService;
    }

    @PostMapping("/{habitId}/complete")
    public HabitLog completedHabit(@PathVariable Long habitId, Authentication authentication){

        String email = authentication.getName();
        return habitLogService.markHabitCompleted(habitId,email);

    }

    @GetMapping("/{habitId}/logs")
    public List<HabitLog> getLogs(@PathVariable Long habitId, Authentication authentication){

        String email = authentication.getName();
        return habitLogService.getHabitLogs(habitId,email);
    }

    @GetMapping("/{habitId}/streak")
    public int getStreak(@PathVariable Long habitId, Authentication authentication){


        String email = authentication.getName();

        return habitLogService.calculateStreaks(habitId,email);

    }

}
