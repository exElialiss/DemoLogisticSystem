package com.dsacademy.execption;

/**
 * класс кастомного исключения, работает при неудачном поиске маршрута.
 */
public class RouteNotFoundException extends RuntimeException {
    /**
     * конструктор исключения.
     * @param message
     */
    public RouteNotFoundException(String message) {
        super(message);
    }
}
