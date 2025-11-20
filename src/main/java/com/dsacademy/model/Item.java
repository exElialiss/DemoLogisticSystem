package com.dsacademy.model;

import java.util.Objects;

/**
 * класс товара.
 */
public class Item {
    private final int id; // идентификатор
    private final double weight; // вес
    private final String name; // наименование
    private final double cost; // стоимость
    private final double volume; // объем

    /**
     * конструктор класса товара.
     * @param id идентификатор
     * @param weight вес
     * @param name наименование
     * @param cost стоимость
     * @param volume объем
     */
    public Item(int id, double weight, String name, double cost, double volume) {
        if (weight <= 0 || volume <= 0 || cost <= 0) {
            throw new IllegalArgumentException("weight and volume can't be 0");
        }
        this.id = id;
        this.weight = weight;
        this.name = name;
        this.cost = cost;
        this.volume = volume;
    }

    /**
     * геттер id.
     * @return id
     */
    public int getId() {
        return id;
    }

    /**
     * геттер volume.
     * @return volume
     */
    public double getVolume() {
        return volume;
    }

    /**
     * геттер cost.
     * @return cost
     */
    public double getCost() {
        return cost;
    }

    /**
     * геттер name.
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * геттер weight.
     * @return weight
     */
    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "id: " + getId() + "; Name: " + getName() + "; weight: " + getWeight() + "; volume: " + getVolume() + "; cost:" + getCost();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true; // Сам себя
        }
        if (obj == null || !(obj instanceof Item)) {
            return false; // Не тот тип или null
        }
        Item other = (Item) obj; // Приведение
        return this.id == other.id; // Сравнение только по id
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); // Хеш только от id (согласован с equals)
    }


}
