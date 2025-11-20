package com.dsacademy.service;

import com.dsacademy.model.Item;
import java.util.List;

/**
 * Класс утилит для коллекций
  */
class CollectionUtils {

    /**
     * метод, который проверяет отсортирован ли список.
     * @param list коллекция, которую проверяем
     * @return возвращает true если список отсортирован
     */
    public boolean isSorted(List<Item> list) {
        if (list.isEmpty()) {
            return true;
        }
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).getId() < list.get(i - 1).getId()) {
                return false;
            }
        }
        return true;
    }
}
