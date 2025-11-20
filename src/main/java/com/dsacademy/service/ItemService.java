package com.dsacademy.service;


import com.dsacademy.model.Item;
import java.util.List;

/**
 * класс для работы с товарами.
 */
public class ItemService {

    /**
     * бинарный поиск по списку товаров.
     * @param list список
     * @param id идентивикатор товара
     * @return возвращает позицию, если найден дубликат или -1
     */
    public int binarySearchById(List<Item> list, int id) {
        int left = 0;
        int right = list.size() - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int midId = list.get(mid).getId();

            if (midId == id) {
                return mid;
            }
            if (midId <  id) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
