package ru.yandex.practicum.gym.utils;

import ru.yandex.practicum.gym.business.Timetable;
import ru.yandex.practicum.gym.params.DayOfWeek;
import ru.yandex.practicum.gym.params.TimeOfDay;
import ru.yandex.practicum.gym.units.Coach;
import ru.yandex.practicum.gym.units.TrainingSession;

import java.util.List;
import java.util.Map;

public class InformationPrinting {
    private Timetable timetable;

    public InformationPrinting(Timetable timetable) {
        this.timetable = timetable;
    }

    // методы вывода в консоль -- вспомогательные, по ТЗ основными являются методы getTrainingSessionsForDay,
    // getTrainingSessionsForDayAndTime и getCountByCoaches()
    public void printTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        if (timetable.getTrainingSessionsForDay(dayOfWeek) == null) {
            System.out.println("Расписание на день не вернуло результатов");
            return;
        }

        System.out.println("Расписание на " + dayOfWeek + ": ");
        for (Map.Entry<TimeOfDay, List<TrainingSession>> timeSessions :
                timetable.getTrainingSessionsForDay(dayOfWeek).entrySet()) {
            System.out.println(timeSessions.getKey());
            for (TrainingSession session : timeSessions.getValue()) {
                System.out.println(session);
            }
        }
    }

    public void printTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        if (timetable.getTrainingSessionsForDayAndTime(dayOfWeek, timeOfDay) == null || timetable.getTrainingSessionsForDayAndTime(dayOfWeek, timeOfDay) == null) {
            System.out.println("Расписание на день и время не вернуло результатов");
            return;
        }
        List<TrainingSession> timeSessions = timetable.getTrainingSessionsForDayAndTime(dayOfWeek,
                timeOfDay);
        System.out.println("Расписание на " + dayOfWeek + ", " + timeOfDay + ": ");
        for (TrainingSession session : timeSessions) {
            System.out.println(session);
        }
    }

    public void printCoachesBySessions(Timetable timetable) {
        Map<Coach, Integer> coachesWork = timetable.getCountByCoaches();

        for (Coach coach : coachesWork.keySet()) {
            System.out.println(coach + ":");
            System.out.println("     Проведено тренировок за неделю: " + coachesWork.get(coach));
        }
    }

}
