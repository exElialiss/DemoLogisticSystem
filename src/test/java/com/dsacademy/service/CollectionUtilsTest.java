package com.dsacademy.service;

import com.dsacademy.model.Item;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CollectionUtilsTest {
    private final CollectionUtils utils = new CollectionUtils();

    private Item item(int id) {
        return new Item(id, 1.0, "test", 1.0, 1.0);
    }

    @Test
    void testSortedList() {
        List<Item> list = List.of(
                item(1),
                item(2),
                item(3)
        );

        assertTrue(utils.isSorted(list));
    }

    @Test
    void testUnsortedList() {
        List<Item> list = List.of(
                item(1),
                item(5),
                item(3) // нарушает порядок
        );

        assertFalse(utils.isSorted(list));
    }

}