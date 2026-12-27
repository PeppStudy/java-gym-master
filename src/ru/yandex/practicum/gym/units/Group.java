package ru.yandex.practicum.gym.units;

import ru.yandex.practicum.gym.params.Age;

public class Group {
    //Если изменится название и возраст, это будет уже другая группа.
    //Если изменится продолжительность, сломается расписание
    private final String title;
    private final Age age;
    private final int duration;

    public Group(String title, Age age, int duration) {
        this.title = title;
        this.age = age;
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return title +
                ", возраст: " + age +
                ", продолжительность: " + duration + " мин.";
    }
}
