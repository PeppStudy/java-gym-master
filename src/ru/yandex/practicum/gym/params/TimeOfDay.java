package ru.yandex.practicum.gym.params;

import java.util.Objects;

public class TimeOfDay implements Comparable<TimeOfDay> {

    //делаем final, чтобы нельзя было случайно изменить и сломать поиск по расписанию
    private final int hours;
    private final int minutes;

    public TimeOfDay(int hours, int minutes) {
        if (hours >= 0 && hours <= 23 && minutes >= 0 && minutes <= 59) {
            this.hours = hours;
            this.minutes = minutes;
        } else {
            System.out.println("Задано несуществующее значение. Будет установлено время по умолчанию (12:00)");
            hours = 12;
            minutes = 0;
            this.hours = hours;
            this.minutes = minutes;
        }
    }

    @Override
    public int compareTo(TimeOfDay o) {
        if (hours != o.hours) return hours - o.hours;
        return minutes - o.minutes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TimeOfDay timeOfDay = (TimeOfDay) o;
        return hours == timeOfDay.hours && minutes == timeOfDay.minutes;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hours, minutes);
    }

    @Override
    public String toString() {
        if (minutes >= 0 && minutes <= 9) {
            return hours + ":" + minutes + "0";
        } else {
            return hours + ":" + minutes;
        }

    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }
}
