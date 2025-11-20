package com.dsacademy.service;

import com.dsacademy.execption.RouteNotFoundException;

import java.util.*;

/**
 * класс Graph представляет граф городов с дорогами между ними и
 * реализует алгоритм Дейкстры для поиска кратчайшего пути.
 */
public class Graph {

    /**
     * структура графа.
     * ключ город, значение map соседнего города и расстояние до него
     */
    private final Map<String, Map<String, Integer>> graph = new HashMap<>();

    /**
     * метод для восстановления пути.
     * @param previous пара соседних городов.
     * @param start стартовый город
     * @param end конечный город
     * @return список городов
     */
    public List<String> path(Map<String, String> previous, String start, String end) {
        List<String> path = new ArrayList<>();
        String current = end;

        if (!previous.containsKey(end) && !start.equals(end)) {  // если конечный город не содержит предыдущего города и не равен старту путь не найден
            return path; // путь не найден
        }

        while (current != null) { // проходим по карте previous от конца к старту
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path); //развернуть
        return path;
    }

    /**
     * добавляем двунаправленное ребро, чтобы двигаться в обратную сторону.
     * @param a первый город
     * @param b второй город
     * @param distance расстояние между городами
     */
    public void addRoad(String a, String b, int distance) {
        //если города не существует, создаем пустую карту
        if (!graph.containsKey(a)) {
            graph.put(a, new HashMap<>());
        }
        graph.get(a).put(b, distance); // добавляем дорогу из a в b

        //делаем то же самое, но в обратную сторону
        if (!graph.containsKey(b)) {
            graph.put(b, new HashMap<>());
        }
        graph.get(b).put(a, distance);
    }

    // Алгоритм Дейкстры

    /**
     * Поиск кратчайшего пути.
     * @param start старовый город
     * @param end город назначения
     * @exception RouteNotFoundException если путь из start в end не найден
     * @return объект с общим расстоянием и путем
     */
    public DijkstraResult dijkstra(String start, String end) {
        //карта расстояний от стартового города до каждого города (инициализируется MAX_VALUE)
        Map<String, Integer> distances = new HashMap<>();
        //карта предыдущих городов для восстановления пути
        Map<String, String> previous = new HashMap<>();
        // очередь с приоритетом город с наименьшим расстоянием извлекается первым
        PriorityQueue<Map.Entry<String, Integer>> queue = new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));

        for (String city : graph.keySet()) {
            distances.put(city, Integer.MAX_VALUE);
        }
        distances.put(start, 0); //расстояние до стартового города
        queue.add(new AbstractMap.SimpleEntry<>(start, 0)); //стартовый город в очереди

        while (!queue.isEmpty()) {
            //извлекаем город с наименьшим расстояние
            Map.Entry<String, Integer> current = queue.poll();
            String currentCity = current.getKey();
            int currentDistance = current.getValue();

            if (currentCity.equals(end)) {
                break; //если конечный город достигнут выходим из цикла
            }

            for (Map.Entry<String, Integer> neighborEntry : graph.get(currentCity).entrySet()) { //проход по всем соседям текущего города
                String neighbor = neighborEntry.getKey(); //соседний  город
                int weight = neighborEntry.getValue(); //расстояние до соседнего города

                int newDist = currentDistance + weight; //новое расстояние до соседнего города

                if (newDist < distances.get(neighbor)) { //если найден более короткий путь
                    distances.put(neighbor, newDist); // обновить расстояние
                    previous.put(neighbor, currentCity); //запоминаем текущий город
                    queue.add(new AbstractMap.SimpleEntry<>(neighbor, newDist)); //добавляем соседа в очереддь
                }
            }
        }

        //восстанавливаем путь
        List<String> path = path(previous, start, end);

        if (path.isEmpty()) {
            throw new RouteNotFoundException("Route from " + start + " in " + end + " not found"); // если путь пустой выбрасывается исключение
        }

        return new DijkstraResult(path, distances.get(end)); // возвращаем путь и расстояние
    }
}