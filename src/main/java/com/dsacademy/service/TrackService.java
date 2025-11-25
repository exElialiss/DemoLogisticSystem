package com.dsacademy.service;

import com.dsacademy.execption.DuplicateItemException;
import com.dsacademy.execption.OverweightException;
import com.dsacademy.execption.VolumeExceededException;
import com.dsacademy.model.Item;
import com.dsacademy.model.Track;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Класс для работы с загрузкой грузовика.
 */
public class TrackService {

    /**
     * метод для простого добавления товаров из списка в грузовик.
     * @param source список товара из которого будет осуществлена загрузка
     * @param track объект в который загружаются товары из source
     * @exception DuplicateItemException выбрасывается после заполгнения грузовика товарами
     * если список дубликатов не пустой.
     */
    public void addAllItem(List<Item> source, Track track) {
        List<Item> target = track.getItemList();
        Comparator<Item> cmp = Comparator.comparingInt(Item::getId); //компаратор для sort и binarySearch

        List<Integer> duplicateIds = new ArrayList<>(); // список для дубликатов
        for (Item c : source) {

            if (target.stream().anyMatch(v -> v.equals(c))) {
                duplicateIds.add(c.getId());
                continue;
            }

            // Проверка вместимости
            if (c.getWeight() + track.getCurrentLoad() > track.getLoadCapacity()) {
                System.err.println("Skip weight item: " + c.getId());
                continue;
            }

            if (c.getVolume() + track.getCurrentVolume() > track.getMaxVolume()) {
                System.err.println("skip volume item: " + c.getId());
                continue;
            }

            // Вставка
            target.add(c);
            track.setFullCostItem(track.getFullCostItem() + c.getCost());
            track.setCurrentLoad(track.getCurrentLoad() + c.getWeight());
            track.setCurrentVolume(track.getCurrentVolume() + c.getVolume());

            System.out.println("Add item: " + c.getId());
        }
        target.sort(cmp);

        // если были дубликаты выкидаем исключение
        if (!duplicateIds.isEmpty()) {
            throw new DuplicateItemException((duplicateIds));
        }
    }

    /**
     * Позволяет добавить одну единицу товара в грузовик.
     * @param item товар, который добавляем
     * @param track грузовик
     */
    public void addItem(Item item, Track track) {
        List<Item> listItem = track.getItemList();

        // проверка на дубликаты внутри грузовика
        if (listItem.stream().anyMatch(c -> c.equals(item))) {
            throw new DuplicateItemException(item.getId());
        }

        //проверка на вместимость
        if (item.getWeight() + track.getCurrentLoad() > track.getLoadCapacity()) {
            throw new OverweightException(item.getWeight());
        }
        //проверка на вместимость
        if (item.getVolume() + track.getCurrentVolume() > track.getMaxVolume()) {
            throw new VolumeExceededException(item.getVolume());
        }

        listItem.add(item); //добавляем груз
        track.setCurrentLoad(track.getCurrentLoad() + item.getWeight()); // увеличиваем загруженность
        track.setCurrentVolume(track.getCurrentVolume() + item.getVolume());
    }

    /**
     * Метод оптимальной загрузки грузовика.
     * Жадный
     *
     * @param source список товара из которого будет осуществлена загрузка
     * @param track объект в который загружаются товары из source
     */
    public void loadTrackOptimally(List<Item> source, Track track) {
        System.out.println(source);
        if (source == null || track == null) {
            throw new IllegalArgumentException("itemList and track must not be null");
        }
        List<Item> copy = new ArrayList<>(source);
        // сравниваем и сортируем по убыванию эффективности (цена / (вес + объем))
        copy.sort((c1, c2) -> {
            double eff1 = c1.getCost() / (c1.getWeight() + c1.getVolume());
            double eff2 = c2.getCost() / (c2.getWeight() + c2.getVolume());
            return Double.compare(eff2, eff1);
        });

        try {
            // используем уже существующий метод для добавления с проверкой дубликатов и вместимости
            addAllItem(copy, track);
        } catch (DuplicateItemException e) {
            // если есть дубликаты
            System.err.println("Duplicate item: " + e.getMessage());
        }
    }
}
