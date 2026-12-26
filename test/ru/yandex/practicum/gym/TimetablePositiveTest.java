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

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class TimetablePositiveTest {

    private Timetable timetable;

    @BeforeEach
    public void createTimetable() {
        timetable = new Timetable();
    }


    @Test
    @DisplayName("При добавлении одной тренировки в пустое расписание за этот день возвращается одна тренировка, за " +
            "другие дни тренировок не возвращается")
    public void testGetTrainingSessionsForDaySingleSession() {
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        System.out.println();
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size(),
                "Количество тренировок " + timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size() + " не " +
                        "соответствует ожидаемому");
        //Проверить, что за вторник не вернулось занятий (уведомление: "В расписании нет занятий на этот день")
        assertNull(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY), "Проверка не должна возвращать тренировок");
    }

    @Test
    @DisplayName("При добавлении нескольких тренировок в расписание тренировки сортируются по времени")
    public void testGetTrainingSessionsForDayMultipleSessions() {
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));
        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size(),
                "Количество тренировок " + timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size() + " не " +
                        "соответствует ожидаемому");
        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        List<TimeOfDay> dayTimes = new ArrayList<>();

        for (TimeOfDay time : timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).keySet()) {
            dayTimes.add(time);
        }

        assertEquals(2, dayTimes.size());
        assertEquals(new TimeOfDay(13, 00), dayTimes.getFirst(), "Время первой тренировки не соответствует ожидаемому");
        assertEquals(new TimeOfDay(20, 00), dayTimes.getLast(), "Время последней тренировки не соответствует " +
                "ожидаемому");
    }

    @Test
    @DisplayName("Получение тренировок за день и время")
    public void testGetTrainingSessionsForDayAndTime() {
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        // Проверить, в понедельник только одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size(),
                "Количество тренировок за день не соответствует ожидаемому");
        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)).size(),
                "Количество тренировок за день и время не соответствует ожидаемому");
    }

    @Test
    @DisplayName("Новая тренировка добавляется в расписании при наличии на то же время тренировки другой группы с " +
            "другим тренером")
    public void testAddTwoTrainingSessionsForTheSameTime() {
        Coach petrovII = new Coach("Петров", "Илья", "Ильич");
        Coach ivanovAV = new Coach("Иванов", "Александр", "Владимирович");
        Group group1 = new Group("Группа №1 Акробатика", Age.CHILD, 45);
        Group group2 = new Group("Группа №2 Акробатика", Age.ADULT, 45);
        TrainingSession group1Monday10_00 = new TrainingSession(group1, petrovII, DayOfWeek.MONDAY,
                new TimeOfDay(10, 0));
        TrainingSession group2Monday10_00 = new TrainingSession(group2, ivanovAV, DayOfWeek.MONDAY,
                new TimeOfDay(10, 0));
        timetable.addNewTrainingSession(group1Monday10_00);
        timetable.addNewTrainingSession(group2Monday10_00);

        List<TrainingSession> testSessions = new ArrayList<>();
        testSessions.add(group1Monday10_00);
        testSessions.add(group2Monday10_00);

        assertEquals(testSessions, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                new TimeOfDay(10, 00)), "Количество тренировок не соответствует ожидаемому");
    }

    @Test
    @DisplayName("Список тренеров содержит всех тренеров в расписании")
    public void testCountByCoachesOrderWithCoachesReverseOrder() {
        Coach petrovII = new Coach("Петров", "Илья", "Ильич");
        Coach ivanovAV = new Coach("Иванов", "Александр", "Владимирович");
        Coach sidorovVV = new Coach("Сидоров", "Владимир", "Владимирович");
        Group group1 = new Group("Группа №1 Акробатика", Age.CHILD, 45);
        Group group2 = new Group("Группа №2 Акробатика", Age.ADULT, 45);
        TrainingSession group1Friday15_00 = new TrainingSession(group2, ivanovAV, DayOfWeek.FRIDAY,
                new TimeOfDay(15, 0));
        TrainingSession group1Monday10_00 = new TrainingSession(group1, petrovII, DayOfWeek.MONDAY,
                new TimeOfDay(10, 0));
        TrainingSession group2Monday09_00 = new TrainingSession(group2, ivanovAV, DayOfWeek.MONDAY,
                new TimeOfDay(9, 0));
        TrainingSession group1Sunday12_00 = new TrainingSession(group2, sidorovVV, DayOfWeek.SUNDAY,
                new TimeOfDay(12, 0));
        timetable.addNewTrainingSession(group1Monday10_00);
        timetable.addNewTrainingSession(group2Monday09_00);
        timetable.addNewTrainingSession(group1Friday15_00);
        timetable.addNewTrainingSession(group1Sunday12_00);

        assertTrue(timetable.getCountByCoaches().containsKey(ivanovAV), "Список тренеров не содержит добавленного " +
                "тренера");
        assertTrue(timetable.getCountByCoaches().containsKey(petrovII), "Список тренеров не содержит добавленного " +
                "тренера");
        assertTrue(timetable.getCountByCoaches().containsKey(sidorovVV), "Список тренеров не содержит добавленного " +
                "тренера");
    }

    @Test
    @DisplayName("Список тренеров возвращает ожидаемое количество тренировок для данного тренера")
    public void testGetCountByCoachesReturnsCoachesExactSessionsNumber() {
        Coach petrovII = new Coach("Петров", "Илья", "Ильич");
        Coach ivanovAV = new Coach("Иванов", "Александр", "Владимирович");
        Group group1 = new Group("Группа №1 Акробатика", Age.CHILD, 45);
        Group group2 = new Group("Группа №2 Акробатика", Age.ADULT, 45);
        TrainingSession group1Friday15_00 = new TrainingSession(group2, ivanovAV, DayOfWeek.FRIDAY,
                new TimeOfDay(15, 0));
        TrainingSession group1Monday10_00 = new TrainingSession(group1, petrovII, DayOfWeek.MONDAY,
                new TimeOfDay(10, 0));
        TrainingSession group2Monday09_00 = new TrainingSession(group2, ivanovAV, DayOfWeek.MONDAY,
                new TimeOfDay(9, 0));
        TrainingSession group1Sunday12_00 = new TrainingSession(group2, ivanovAV, DayOfWeek.SUNDAY,
                new TimeOfDay(12, 0));
        timetable.addNewTrainingSession(group1Monday10_00);
        timetable.addNewTrainingSession(group2Monday09_00);
        timetable.addNewTrainingSession(group1Friday15_00);
        timetable.addNewTrainingSession(group1Sunday12_00);

        assertEquals(1, timetable.getCountByCoaches().get(petrovII), "Количество тренировок отличается от ожидеамого");
        assertEquals(3, timetable.getCountByCoaches().get(ivanovAV), "Количество тренировок отличается от ожидеамого");
    }


}
