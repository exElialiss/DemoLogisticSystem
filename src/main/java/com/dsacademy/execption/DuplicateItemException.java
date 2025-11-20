package com.dsacademy.execption;

import java.util.List;

/**
 * класс кастомного исключения, работает при поиске дубликатов.
 */
public class DuplicateItemException extends RuntimeException {
    /**
     * конструктор для исключения для одного объекта.
     * @param id
     */
    public DuplicateItemException(int id) {
        super("Item with id " + id + " has been already loaded");
    }

    /**
     * конструктор для исключения для списка объкетов.
     * @param ids
     */
    public DuplicateItemException(List<Integer> ids) {
        super("Duplicate cargo id: " + ids);
    }
}
