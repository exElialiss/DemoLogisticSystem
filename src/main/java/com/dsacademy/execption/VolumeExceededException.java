package com.dsacademy.execption;

/**
 * класс кастомного исключения, работает в ситуациях когда товар не помещается.
 */
public class VolumeExceededException extends RuntimeException {
    /**
     * конструктор исключения.
     * @param volume
     */
    public VolumeExceededException(double volume) {
        super("Cargo with weight " + volume + "won't fit");
    }
}
