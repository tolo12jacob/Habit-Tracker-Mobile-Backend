package com.jacob.habittracker.repository;

import com.jacob.habittracker.entity.Habit;
import com.jacob.habittracker.entity.HabitLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface HabitLogRepository extends JpaRepository<HabitLog,Long> {


    Optional<HabitLog> findByHabitAndCompletionDate(Habit habit, LocalDate completionDate);

    List<HabitLog> findByHabit(Habit habit);

    List<HabitLog> findByHabitAndCompletedTrueOrderByCompletionDateDesc(Habit habit);

}
