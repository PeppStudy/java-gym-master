package ru.yandex.practicum.gym.comparator;

import ru.yandex.practicum.gym.units.Coach;

import java.util.Comparator;

public class CoachesWorkComparator implements Comparator<Coach> {

    @Override
    public int compare(Coach coach1, Coach coach2) {
        return coach2.getSessions() - coach1.getSessions();
    }
}
