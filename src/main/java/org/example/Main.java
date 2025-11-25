package org.example;

import com.dsacademy.execption.DuplicateItemException;
import com.dsacademy.execption.RouteNotFoundException;
import com.dsacademy.model.*;
import com.dsacademy.service.DijkstraResult;
import com.dsacademy.service.Graph;
import com.dsacademy.service.TrackService;


import java.util.*;


/**
 * класс Main.
 */
public class Main {

    /**
     * точка входа в программу.
     * @param args
     */
    public static void main(String[] args) {
        List<Item> itemList = new ArrayList<>();
        itemList.add(new Item(1, 10, "keyboard", 300, 5));
        itemList.add(new Item(2, 20, "phone", 500, 2));
        itemList.add(new Item(3, 5, "hands clock", 700, 20));
        itemList.add(new Item(4, 15, "laptop", 400, 3));
        itemList.add(new Item(2, 20, "phone", 500, 2));
//        System.out.println(itemList);

        // Создаём трек
        Track track = new Track("track", 100, 50, 0, 0, 0);

        // Создаём сервис
        TrackService service = new TrackService();

        try {
            // Загружаем трек
            service.loadTrackOptimally(itemList, track);
        } catch (DuplicateItemException e) {
            System.out.println("Caught duplicate exception: " + e.getMessage());
        }

        // Выводим содержимое трека после загрузки
        System.out.println("Track after loading");
        System.out.println(track);

        // Дополнительно: можно вывести суммарный вес, объём
        System.out.println("Current Load: " + track.getCurrentLoad());
        System.out.println("Current Volume: " + track.getCurrentVolume());
        System.out.println("Current Cost: " + track.getFullCostItem());

        Graph graph = getGraph();


        try {
            DijkstraResult result = graph.dijkstra("St.P", "Krasnoyarsk");
            System.out.println("Path: " + result.getPath());
            System.out.println("Distance: " + result.getDistance());
            DijkstraResult result2 = graph.dijkstra("Kazan", "Uglich");
        } catch (RouteNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static Graph getGraph() {
        Graph graph = new Graph();

        // Добавляем дороги
        graph.addRoad("St.P", "Moscow", 705);
        graph.addRoad("Moscow", "Nizhniy Novgorod", 420);
        graph.addRoad("Moscow", "Kazan", 830);
        graph.addRoad("Nizhniy Novgorod", "Kazan", 390);
        graph.addRoad("Nizhniy Novgorod", "Samara", 700);
        graph.addRoad("Kazan", "Samara", 450);
        graph.addRoad("Kazan", "Ufa", 530);
        graph.addRoad("Kazan", "Ekb", 860);
        graph.addRoad("Samara", "Ufa", 460);
        graph.addRoad("Ufa", "Ekb", 530);
        graph.addRoad("Ufa", "Chelyabinsk", 410);
        graph.addRoad("Chelyabinsk", "Ekb", 200);
        graph.addRoad("Chelyabinsk", "Novosibirsk", 1570);
        graph.addRoad("Ekb", "Novosibirsk", 1470);
        graph.addRoad("Novosibirsk", "Krasnoyarsk", 790);
        return graph;
    }


}