package com.dsacademy.model;

/**
 * класс наследник.
 * @see AbstractFreightTransport
 */
public class Track extends AbstractFreightTransport {


    /**
     * конструктор класса.
     * @param type
     * @param loadCapacity
     * @param maxVolume
     * @param currentVolume
     * @param currentLoad
     * @param fullCostItem
     */
    public Track(String type, double loadCapacity, double maxVolume, double currentVolume, double currentLoad, double fullCostItem) {
        super(type, loadCapacity, maxVolume, currentVolume, currentLoad, fullCostItem);
    }

    @Override
    public String toString() {
        return "| Type Transport: " + getType() + " | load capacity: " + getLoadCapacity() + " | max volume; " + getMaxVolume() + " | current volume; " + getCurrentVolume() + " | current load; " + getCurrentLoad() + " | list of item;" + getItemList();
    }
}
