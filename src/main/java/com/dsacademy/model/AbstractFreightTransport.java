package com.dsacademy.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс грузового транспорта.
 * можно масштабировать
 */
public abstract class AbstractFreightTransport {
    private final String type; // тип грузового транспорта
    private final double loadCapacity; //грузоподъемность
    private final double maxVolume; // максимальная вместимость
    private double currentVolume; //текущий занятый объем
    private double currentLoad; // тякущая загруженность
    private double fullCostItem; // полная стоимость всего груза
    private List<Item> itemList = new ArrayList<>(); // для хранения груза

    /**
     * конструктор класса.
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

    /**
     * геттер FullCostItem.
     * @return fullCostItem
     */
    public double getFullCostItem() {
        return fullCostItem;
    }

    /**
     * сеттер fullCostItem.
     * @param fullCostItem полная стоимость товаров грузовике
     */
    public void setFullCostItem(double fullCostItem) {
        this.fullCostItem = fullCostItem;
    }

    /**
     * геттер CurrentLoad.
     * @return CurrentLoad
     */
    public double getCurrentLoad() {
        return currentLoad;
    }

    /**
     * геттер ItemList.
     * @return itemList
     */
    public List<Item> getItemList() {
        return itemList;
    }

    /**
     * сеттер ItemList.
     * @param itemList
     */
    public void setItemList(List<Item> itemList) {
        this.itemList = itemList;
    }

    /**
     * геттер CurrentVolume.
     * @return currentVolume
     */
    public double getCurrentVolume() {
        return currentVolume;
    }

    /**
     * геттер MaxVolume.
     * @return maxVolume
     */
    public double getMaxVolume() {
        return maxVolume;
    }

    /**
     * геттер LoadCapacity.
     * @return loadCapacity
     */
    public double getLoadCapacity() {
        return loadCapacity;
    }

    /**
     * геттер Type.
     * @return type
     */
    public String getType() {
        return type;
    }

    /**
     * сеттер currentLoad.
     * @param currentLoad
     */
    public void setCurrentLoad(double currentLoad) {
        this.currentLoad = currentLoad;
    }

    /**
     * сеттер currentVolume.
     * @param currentVolume
     */
    public void setCurrentVolume(double currentVolume) {
        this.currentVolume = currentVolume;
    }
}
