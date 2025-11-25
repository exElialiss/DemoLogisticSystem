package com.dsacademy.model;

import lombok.*;

import java.util.Objects;

/**
 * класс товара.
 */


@Getter
@ToString
@EqualsAndHashCode
public class Item {
    /**
     * -- GETTER --
     *  геттер id.
     *
     * @return id
     */
    private final int id; // идентификатор
    private final double weight; // вес
    /**
     * -- GETTER --
     *  геттер name.
     *
     * @return name
     */
    private final String name; // наименование
    /**
     * -- GETTER --
     *  геттер cost.
     *
     * @return cost
     */
    private final double cost; // стоимость
    /**
     * -- GETTER --
     *  геттер volume.
     *
     * @return volume
     */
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
}
