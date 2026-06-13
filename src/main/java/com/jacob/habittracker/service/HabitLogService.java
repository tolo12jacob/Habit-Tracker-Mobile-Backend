package com.jacob.habittracker.service;


import com.jacob.habittracker.entity.Habit;
import com.jacob.habittracker.entity.HabitLog;
import com.jacob.habittracker.entity.User;
import com.jacob.habittracker.repository.HabitLogRepository;
import com.jacob.habittracker.repository.HabitRepository;
import com.jacob.habittracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class HabitLogService {

    private final HabitLogRepository habitLogRepository;

    private final HabitRepository habitRepository;

    private final UserRepository userRepository;

    public HabitLogService(HabitLogRepository habitLogRepository, HabitRepository habitRepository, UserRepository userRepository) {
        this.habitLogRepository = habitLogRepository;
        this.habitRepository = habitRepository;
        this.userRepository = userRepository;
    }


    public HabitLog markHabitCompleted(Long habitId, String email){

        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        Habit habit = habitRepository.findByIdAndUser(habitId,user).orElseThrow(() -> new RuntimeException("Habit not found"));

        LocalDate today = LocalDate.now();

        HabitLog habitLog = habitLogRepository.findByHabitAndCompletionDate(habit,today)
                .orElse(new HabitLog(today, true,habit));

        habitLog.setCompleted(true);

        return habitLogRepository.save(habitLog);

    }

    public List<HabitLog> getHabitLogs(Long habitId, String email){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Habit habit = habitRepository.findByIdAndUser(habitId,user).orElseThrow(() -> new RuntimeException("Habit not found"));

        return habitLogRepository.findByHabit(habit);
    }

    public int calculateStreaks(Long habitId, String email){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Habit habit = habitRepository.findByIdAndUser(habitId,user).orElseThrow(() -> new RuntimeException("Habit not found"));

        List<HabitLog> completedLogs = habitLogRepository.findByHabitAndCompletedTrueOrderByCompletionDateDesc(habit);

        int streak = 0;
        LocalDate expectedDate = LocalDate.now();

        for(HabitLog log : completedLogs){
            if(log.getCompletionDate().isEqual(expectedDate)){
                streak++;
                expectedDate = expectedDate.minusDays(1);
            }
            else if(log.getCompletionDate().isBefore(expectedDate)){
                break;
            }
        }
        return streak;

    }


}
