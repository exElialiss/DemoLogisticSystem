package com.dsacademy.service;

import java.util.List;

/**
 * класс для красивого вывода результата работы алгоритма.
 */
public class DijkstraResult {
    private final List<String> path; //здесь хранится путь
    private final int distance; // здесь хранится расстояние

    /**
     * конструктор класса.
     * @param path путь
     * @param distance расстояние
     */
    public DijkstraResult(List<String> path, int distance) {
        this.path = path;
        this.distance = distance;
    }

    /**
     * геттер path.
     * @return path
     */
    public List<String> getPath() {
        return path;
    }

    /**
     * геттер distance.
     * @return distance
     */
    public int getDistance() {
        return distance;
    }
}
