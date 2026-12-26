package ru.yandex.practicum.gym.units;

import ru.yandex.practicum.gym.params.Age;
import ru.yandex.practicum.gym.params.DayOfWeek;
import ru.yandex.practicum.gym.params.TimeOfDay;

import java.util.Objects;

public class TrainingSession {
    // тренера можно подменить, время перенести, а группу менять не надо
    private final Group group;
    private Coach coach;
    private DayOfWeek dayOfWeek;
    private TimeOfDay timeOfDay;

    public TrainingSession(Group group, Coach coach, DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        if (group == null) {
            System.out.println("Вы ввели несуществующую группу. Для предотвращения падения программы будет создана " +
                    "новая техническая группа");
            group = new Group("Техническая группа", Age.ADULT, 0);
        }

        if (coach == null) {
            System.out.println("Вы ввели несуществующего тренера. Для предотвращения падения программы будет создан " +
                    "новый технический тренер");
            coach = new Coach("Лично", "Наш", "Директор");
        }

        if (dayOfWeek == null) {
            System.out.println("Вы ввели несуществующий день недели. Будет установлен день по умолчанию: воскресенье");
            dayOfWeek = DayOfWeek.SUNDAY;
        }

        this.group = group;
        this.coach = coach;
        this.dayOfWeek = dayOfWeek;
        this.timeOfDay = timeOfDay;
    }

    public Group getGroup() {
        return group;
    }

    public Coach getCoach() {
        return coach;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public TimeOfDay getTimeOfDay() {
        return timeOfDay;
    }

    @Override
    public String toString() {
        return group + ", тренер: " + coach + " (в " + dayOfWeek + ", " + timeOfDay + ")";
    }

    // сравнение тренировок группы без учета тренера
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TrainingSession that = (TrainingSession) o;
        return Objects.equals(getGroup(), that.getGroup()) && getDayOfWeek() == that.getDayOfWeek() && Objects.equals(getTimeOfDay(), that.getTimeOfDay());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getGroup(), getDayOfWeek(), getTimeOfDay());
    }
}
