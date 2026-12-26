package ru.yandex.practicum.gym;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.gym.business.Timetable;
import ru.yandex.practicum.gym.params.Age;
import ru.yandex.practicum.gym.params.DayOfWeek;
import ru.yandex.practicum.gym.params.TimeOfDay;
import ru.yandex.practicum.gym.units.Coach;
import ru.yandex.practicum.gym.units.Group;
import ru.yandex.practicum.gym.units.TrainingSession;

import static org.junit.jupiter.api.Assertions.*;

public class TimetableNegativeTest {

    private Timetable timetable;

    @BeforeEach
    public void createTimetable() {
        timetable = new Timetable();
    }

    @Test
    @DisplayName("При назначении тренера на время, уже занятое его тренировкой, новая тренировка не добавляется")
    public void testAddCoachToTimeHeJustOccupies() {
        Coach sidorovAU = new Coach("Сидоров", "Алексей", "Ульянович");
        Group group1 = new Group("Гимнастика", Age.ADULT, 45);
        TrainingSession session1 = new TrainingSession(group1, sidorovAU, DayOfWeek.MONDAY, new TimeOfDay(9, 0));
        timetable.addNewTrainingSession(session1);

        // Проверяем, что тренировка добавлена в расписание
        assertEquals(session1,
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(9, 0)).getLast());

        Group group2 = new Group("Акробатика", Age.CHILD, 45);
        TrainingSession session2 = new TrainingSession(group2, sidorovAU, DayOfWeek.MONDAY, new TimeOfDay(9, 0));
        timetable.addNewTrainingSession(session2);

        // Проверяем, что в расписании только одна тренировка
        assertEquals(1, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(9, 0)).size());
        // Проверяем, что это по-прежнему первая тренировка
        assertEquals(session1,
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(9, 0)).getLast());
    }

    @Test
    @DisplayName("Назначение группы на время, уже занятое ее тренировкой")
    public void testAddGroupToTimeItJustOccupies() {
        Coach sidorovAU = new Coach("Сидоров", "Алексей", "Ульянович");
        Group group1 = new Group("Гимнастика", Age.ADULT, 45);
        TrainingSession session1 = new TrainingSession(group1, sidorovAU, DayOfWeek.MONDAY, new TimeOfDay(9, 0));
        timetable.addNewTrainingSession(session1);

        // Проверяем, что тренировка добавлена в расписание
        assertEquals(session1,
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(9, 0)).getLast());

        Coach petrovII = new Coach("Петров", "Иван", "Ильич");
        TrainingSession session2 = new TrainingSession(group1, petrovII, DayOfWeek.MONDAY, new TimeOfDay(9, 0));
        timetable.addNewTrainingSession(session2);

        // Проверяем, что в расписании только одна тренировка
        assertEquals(1, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(9, 0)).size());
        // Проверяем, что это тренировка первой группы
        assertEquals(session1,
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(9, 0)).getLast());
    }

    @Test
    @DisplayName("При отсутствии тренировок на этот день метод getTrainingSessionsForDay() не возвращает записей")
    public void testGetTrainingSessionsForDayReturnsNullForEmptyDay() {
        assertNull(timetable.getTrainingSessionsForDay(DayOfWeek.SUNDAY), "Некорректный возвращаемый результат");
    }

    @Test
    @DisplayName("При отсутствии тренировок на этот день и время метод getTrainingSessionsForDayAndTime() " +
            "не возвращает записей")
    public void testGetTrainingSessionsForDayAndTimeReturnsNullForEmptyDayAndTime() {
        assertNull(timetable.getTrainingSessionsForDayAndTime(DayOfWeek.SATURDAY, new TimeOfDay(15, 25)),
                "Некорректный возвращаемый результат");
    }

    @Test
    @DisplayName("При отсутствии тренировок в расписании метод getCountByCoaches() не возвращает записей")
    public void testGetCountByCoachesReturnsNullForEmptyTimetable() {
        assertNull(timetable.getCountByCoaches(),"Некорректный " +
                "возвращаемый результат");
    }

    @Test
    @DisplayName("При создании тренировки задано некорректное время")
    public void testCreateTrainingSessionWithIncorrectTime() {
        Coach petrovII = new Coach("Петров", "Илья", "Ильич");
        Group group1 = new Group("Группа №1 Акробатика", Age.CHILD, 45);
        TrainingSession session = new TrainingSession(group1, petrovII, DayOfWeek.FRIDAY, new TimeOfDay(25, 60));

        System.out.println(session);
        assertEquals(12, session.getTimeOfDay().getHours());
        assertEquals(0, session.getTimeOfDay().getMinutes());
    }

}
