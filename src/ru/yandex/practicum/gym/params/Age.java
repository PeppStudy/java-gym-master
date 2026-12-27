package ru.yandex.practicum.gym.params;

public enum Age {
    CHILD("Дети"),
    ADULT("Взрослые");

    private final String label;

    Age(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
