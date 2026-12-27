package ru.yandex.practicum.gym.params;

public enum DayOfWeek {
    MONDAY("ПОНЕДЕЛЬНИК"),
    TUESDAY("ВТОРНИК"),
    WEDNESDAY("СРЕДУ"),
    THURSDAY("ЧЕТВЕРГ"),
    FRIDAY("ПЯТНИЦУ"),
    SATURDAY("СУББОТУ"),
    SUNDAY("ВОСКРЕСЕНЬЕ");

    private final String label;

    DayOfWeek(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
