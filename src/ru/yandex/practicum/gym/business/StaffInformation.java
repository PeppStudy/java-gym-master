package ru.yandex.practicum.gym.business;

import ru.yandex.practicum.gym.comparator.CoachesWorkComparator;
import ru.yandex.practicum.gym.params.DayOfWeek;
import ru.yandex.practicum.gym.params.TimeOfDay;
import ru.yandex.practicum.gym.units.Coach;
import ru.yandex.practicum.gym.units.TrainingSession;

import java.util.*;

public class StaffInformation {
    private Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> timetable;
    TimetableInformation timetableInformation;

    public StaffInformation(Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> timetable, TimetableInformation timetableInformation) {
        this.timetable = timetable;
        this.timetableInformation = timetableInformation;
    }

    // проверяем, не назначено ли у данного тренера занятия на это время (в данной релизации длительность занятия не
    // учитываем)
    public boolean ifCoachIsAvailable(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        if (!timetable.containsKey(day) || !timetable.get(day).containsKey(time)) { // если день в расписании вообще не
            // заполнен или такого времени еще нет, то и тренер свободен
            return true;
        }
        else {
            List<TrainingSession> sessions = timetable.get(day).get(time);
            Coach thisCoach = trainingSession.getCoach();

            // проверяем по всем тренировкам, не ведет ли их данный тренер
            for (TrainingSession session : sessions) {
                if (session.getCoach().equals(thisCoach)) {
                    System.out.println("У этого тренера уже назначена тренинровка на то же время!");
                    return false;
                }
            }
            return true;
        }
    }

    // проверяем, не стоит ли на это время тренировка этой же группы
    public boolean ifGroupIsAvailable(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        if (!timetable.containsKey(day) || !timetable.get(day).containsKey(time)) { // если день в расписании вообще не
            // заполнен или такого времени еще нет, то группа не занимается
            return true;
        }
        else {
            List<TrainingSession> sessions = timetable.get(day).get(time);
            for (TrainingSession session : sessions) {
                if (trainingSession.equals(session)) {
                    System.out.println("В это время данная группа уже тренируется с тренером: " + session.getCoach());
                    return false;
                }
            }
            return true;
        }
    }

    // вытаскиваем всех тренеров из тренировок дня в список и сортируем по количеству тренировок
    public List<Coach> getCoachesSortedList() {
        CoachesWorkComparator comparator = new CoachesWorkComparator();
        List<TrainingSession> allSessionsForTheTime = timetableInformation.getAllTrainingSessions();
        List<Coach> coachesList = new ArrayList<>();

        for (TrainingSession session : allSessionsForTheTime) {
            if (!coachesList.contains(session.getCoach())) {
                coachesList.add(session.getCoach());
            }
        }

        coachesList.sort(comparator);
        return coachesList;
    }

    // собственно метод, возвращающий список тренеров с количеством тренировок, отсортированный по убыванию
    public Map<Coach, Integer> getCountByCoaches() {
        Map<Coach, Integer> coachesListBySessionsNumber = new HashMap<>();
        List<Coach> coachesList = getCoachesSortedList();

        if (coachesList.isEmpty()) {
            System.out.println("На этой неделе никто из тренеров не работал");
            return null;
        } else {
            for (Coach coach : coachesList) {
                if (coach != null) {
                    coachesListBySessionsNumber.put(coach, coach.getSessions());
                }
            }
        }

        return coachesListBySessionsNumber;
    }

}
