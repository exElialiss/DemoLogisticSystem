package com.dsacademy.execption;

/**
 * класс кастомного исключения, работает при перегрузке.
 */
public class OverweightException extends RuntimeException {
    /**
     * конструктор исключения.
     * @param weight
     */
    public OverweightException(double weight) {
        super("Cargo with weight " + weight + "won't fit");
    }
}
