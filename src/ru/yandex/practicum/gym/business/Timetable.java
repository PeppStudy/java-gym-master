package ru.yandex.practicum.gym.business;

import ru.yandex.practicum.gym.comparator.TimeOfDayComparator;
import ru.yandex.practicum.gym.params.DayOfWeek;
import ru.yandex.practicum.gym.params.TimeOfDay;
import ru.yandex.practicum.gym.units.Coach;
import ru.yandex.practicum.gym.units.TrainingSession;

import java.util.*;

public class Timetable {
       //     дней недели фиксированное число (Enum), поэтому берем EnumMap для внешней хеш-таблицы
    private Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> timetable =
            new EnumMap<>(DayOfWeek.class);

    TimetableInformation timetableInformation = new TimetableInformation(timetable);
    StaffInformation staffInformation = new StaffInformation(timetable, timetableInformation);

    public Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> getTimetable() {
        return timetable;
    }

    //сохраняем занятие в расписании
    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        // проверяем, не назначена ли на это время тренировка этой же группы или занятие для этого тренера
        if (staffInformation.ifGroupIsAvailable(trainingSession) && staffInformation.ifCoachIsAvailable(trainingSession)) {
            // добавляем тренировку в существующий день
            if (timetable.containsKey(day)) {
                Map<TimeOfDay, List<TrainingSession>> dayTimetable = timetable.get(day);
                // и в существующее время
                if (dayTimetable.containsKey(time)) {
                    dayTimetable.get(time).add(trainingSession);
                }
                // или создаем новое время
                else {
                    List<TrainingSession> sessions = new ArrayList<>();
                    sessions.add(trainingSession);
                    dayTimetable.put(time, sessions);
                }
            }
            // и новый день, сразу используя компаратор для выравнивания по времени
            else {
                List<TrainingSession> sessions = new ArrayList<>();
                sessions.add(trainingSession);
                Map<TimeOfDay, List<TrainingSession>> dayTimetable = new TreeMap<>(new TimeOfDayComparator());
                dayTimetable.put(time, sessions);
                timetable.put(day, dayTimetable);
            }

            // В любом случае получаем тренера из добавленной тренировки и увеличиваем
            // количество его тренировок на одну. Поскольку по умолчанию int = 0, NPE не будет
            Coach coach = trainingSession.getCoach();
            int coachSessions = coach.getSessions();
            coach.setSessions(coachSessions += 1);
        }
    }

    public Map<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetableInformation.getTrainingSessionsForDay(dayOfWeek);
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        return timetableInformation.getTrainingSessionsForDayAndTime(dayOfWeek, timeOfDay);
    }

    public Map<Coach, Integer> getCountByCoaches() {
        return staffInformation.getCountByCoaches();
    }

}


