package com.jacob.habittracker.service;

import com.jacob.habittracker.dto.HabitRequest;
import com.jacob.habittracker.entity.Habit;
import com.jacob.habittracker.entity.User;
import com.jacob.habittracker.repository.HabitRepository;
import com.jacob.habittracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitService {

    private final HabitRepository habitRepository;
    private final UserRepository userRepository;

    public HabitService(HabitRepository habitRepository, UserRepository userRepository) {
        this.habitRepository = habitRepository;
        this.userRepository = userRepository;
    }

    public Habit createHabit(HabitRequest request, String email){


        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Habit habit = new Habit(request.getTitle(),request.getDescription(),user);

        return habitRepository.save(habit);

    }

    public List<Habit> getUserHabits(String email){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return habitRepository.findByUser(user);
    }

    public Habit updateHabit(Long id, HabitRequest request, String email){


        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        Habit habit = habitRepository.findByIdAndUser(id,user).orElseThrow(() -> new RuntimeException("Habit not found"));

        habit.setTitle(request.getTitle());

        habit.setDescription(request.getDescription());

        return habitRepository.save(habit);


    }


    public String deleteHabit(Long id, String email){

        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        Habit habit = habitRepository.findByIdAndUser(id,user).orElseThrow(() -> new RuntimeException("Habit not found"));

        habitRepository.delete(habit);

        return "Habit deleted successfully";

    }

}
