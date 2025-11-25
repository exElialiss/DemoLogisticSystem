package com.dsacademy.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс грузового транспорта.
 * Можно масштабировать
 */
@Getter
@AllArgsConstructor
public abstract class AbstractFreightTransport {
    /**
     * -- GETTER --
     *  геттер Type.
     *
     * @return type
     */
    private final String type; // тип грузового транспорта
    /**
     * -- GETTER --
     *  геттер LoadCapacity.
     *
     * @return loadCapacity
     */
    private final double loadCapacity; //грузоподъемность
    /**
     * -- GETTER --
     *  геттер MaxVolume.
     *
     * @return maxVolume
     */
    private final double maxVolume; // максимальная вместимость
    /**
     * -- GETTER --
     *  геттер CurrentVolume.
     *
     *
     * -- SETTER --
     *  сеттер currentVolume.
     *
     @return currentVolume
      * @param currentVolume
     */
    @Setter
    private double currentVolume; //текущий занятый объем
    /**
     * -- GETTER --
     *  геттер CurrentLoad.
     *
     *
     * -- SETTER --
     *  сеттер currentLoad.
     *
     @return CurrentLoad
      * @param currentLoad
     */
    @Setter
    private double currentLoad; // текущая загруженность
    /**
     * -- GETTER --
     *  геттер FullCostItem.
     *
     *
     * -- SETTER --
     *  сеттер fullCostItem.
     *
     @return fullCostItem
      * @param fullCostItem полная стоимость товаров грузовике
     */
    @Setter
    private double fullCostItem; // полная стоимость всего груза
    /**
     * -- GETTER --
     *  геттер ItemList.
     *
     *
     * -- SETTER --
     *  сеттер ItemList.
     *
     @return itemList
      * @param itemList
     */
    @Setter
    private List<Item> itemList = new ArrayList<>(); // для хранения груза

    /**
     * Конструктор класса.
     * @param type тип транспорта
     * @param loadCapacity грузоподъемность
     * @param maxVolume максимальная вместимость
     * @param currentVolume текущий занятый объем
     * @param currentLoad тякущая загруженность
     * @param fullCostItem полная стоимость всего груза
     */
    public AbstractFreightTransport(String type, double loadCapacity, double maxVolume, double currentVolume, double currentLoad, double fullCostItem) {
        this.type = type;
        this.loadCapacity = loadCapacity;
        this.maxVolume = maxVolume;
        this.currentVolume = currentVolume;
        this.currentLoad = currentLoad;
        this.fullCostItem = fullCostItem;
    }

}
