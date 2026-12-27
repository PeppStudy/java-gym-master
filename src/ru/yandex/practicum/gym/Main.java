package ru.yandex.practicum.gym;

import ru.yandex.practicum.gym.business.Timetable;
import ru.yandex.practicum.gym.params.Age;
import ru.yandex.practicum.gym.params.DayOfWeek;
import ru.yandex.practicum.gym.params.TimeOfDay;
import ru.yandex.practicum.gym.units.Coach;
import ru.yandex.practicum.gym.units.Group;
import ru.yandex.practicum.gym.units.TrainingSession;
import ru.yandex.practicum.gym.utils.InformationPrinting;

// Весь класс с примерами, просто для удобства
public class Main {
    public static void main(String[] args) {
        Timetable week38Timetable = new Timetable();
        InformationPrinting informationPrinting = new InformationPrinting(week38Timetable);

        Coach ivanovAV = new Coach("Иванов", "Александр", "Владимирович");
        Coach petrovII = new Coach("Петров", "Илья", "Ильич");
        Coach sidorovYuA = new Coach("Сидоров", "Юлиан", "Алиевич");
        Group group1 = new Group("Группа №1 Акробатика", Age.CHILD, 45);
        Group group2 = new Group("Группа №2 Акробатика", Age.ADULT, 45);
        Group group3 = new Group("Группа №3 Гимнастика", Age.CHILD, 50);


        TrainingSession group1Monday10_00 = new TrainingSession(group1, petrovII, DayOfWeek.MONDAY,
                new TimeOfDay(10, 0));
        TrainingSession group2Monday10_00 = new TrainingSession(group2, ivanovAV, DayOfWeek.MONDAY,
                new TimeOfDay(10, 0));
        TrainingSession group2Sunday10_00 = new TrainingSession(group2, petrovII, DayOfWeek.SUNDAY,
                new TimeOfDay(10, 0));
        TrainingSession group3Monday11_00 = new TrainingSession(group3, petrovII, DayOfWeek.MONDAY,
                new TimeOfDay(11, 0));

        TrainingSession group1Friday10_00 = new TrainingSession(group1, petrovII, DayOfWeek.FRIDAY,
                new TimeOfDay(10, 0));
        TrainingSession group3Friday11_00 = new TrainingSession(group3, sidorovYuA, DayOfWeek.FRIDAY,
                new TimeOfDay(11, 0));

        week38Timetable.addNewTrainingSession(group2Monday10_00);
        week38Timetable.addNewTrainingSession(group2Sunday10_00);
        week38Timetable.addNewTrainingSession(group3Monday11_00);
        week38Timetable.addNewTrainingSession(group3Friday11_00);
        week38Timetable.addNewTrainingSession(group1Monday10_00);
        week38Timetable.addNewTrainingSession(group1Friday10_00);

        week38Timetable.getTrainingSessionsForDay(DayOfWeek.FRIDAY);
        week38Timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(10, 00));
        week38Timetable.getCountByCoaches();

        informationPrinting.printTrainingSessionsForDay(DayOfWeek.MONDAY);
        informationPrinting.printTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(10, 0));
        informationPrinting.printCoachesBySessions(week38Timetable);

    }
}
