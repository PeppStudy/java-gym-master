package ru.yandex.practicum.gym.business;

import ru.yandex.practicum.gym.params.DayOfWeek;
import ru.yandex.practicum.gym.params.TimeOfDay;
import ru.yandex.practicum.gym.units.TrainingSession;

import java.util.*;

public class TimetableInformation {
    private Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> timetable;
    private Map<TimeOfDay, List<TrainingSession>> trainingSessionsForDay;
    private List<TrainingSession> trainingSessionsForDayAndTime;

    public TimetableInformation(Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> timetable) {
        this.timetable = timetable;
    }

    //   получаем тренировки за день, записываем в переменную или выводим ошибку
    public int returnTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        if (timetable == null || !timetable.containsKey(dayOfWeek)) {
            return 1;
        }
        else {
            trainingSessionsForDay = timetable.get(dayOfWeek);
            return 0;
        }
    }

    // возвращаем переменную с тренировками за день
    public Map<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        if (returnTrainingSessionsForDay(dayOfWeek) == 1) {
            System.out.println("В расписании нет занятий на этот день");
            return null;
        }
        returnTrainingSessionsForDay(dayOfWeek);
        return trainingSessionsForDay;
    }

    // получаем тренировки за день и время, записываем в переменную или выводим ошибку
    public int returnTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        Map<TimeOfDay, List<TrainingSession>> daySessions = getTrainingSessionsForDay(dayOfWeek);
        if (timetable == null || daySessions == null || !daySessions.containsKey(timeOfDay)) {
            return 1;
        }
        else {
            trainingSessionsForDayAndTime = daySessions.get(timeOfDay);
            return 0;
        }
    }

    // возвращаем переменную с тренировками за день и время
    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        if (returnTrainingSessionsForDayAndTime(dayOfWeek, timeOfDay) == 1) {
            System.out.println("В расписании нет занятий на это время");
            return null;
        }
        return trainingSessionsForDayAndTime;
    }

    // получаем все тренировки за неделю, используя методы для дня и времени
    public List<TrainingSession> getAllTrainingSessions() {
        List<TrainingSession> allSessionsForTheTime = new ArrayList<>();

        for (DayOfWeek dayOfWeek : timetable.keySet()) {
            Map<TimeOfDay, List<TrainingSession>> daySessions = getTrainingSessionsForDay(dayOfWeek);

            for (TimeOfDay timeOfDay : daySessions.keySet()) {
                List<TrainingSession> theseSessions = getTrainingSessionsForDayAndTime(dayOfWeek, timeOfDay);
                if (allSessionsForTheTime != null && theseSessions != null) {
                    allSessionsForTheTime.addAll(theseSessions);
                }
            }
        }
        return allSessionsForTheTime;
    }






}
