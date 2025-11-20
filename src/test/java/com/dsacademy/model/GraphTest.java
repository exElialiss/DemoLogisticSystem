package com.dsacademy.model;

import com.dsacademy.execption.RouteNotFoundException;
import com.dsacademy.service.DijkstraResult;
import com.dsacademy.service.Graph;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GraphTest {

    @Test
    void testShortestPaths() {
        Graph g = new Graph();
        g.addRoad("A", "B", 1);
        g.addRoad("B", "C", 1);
        g.addRoad("A", "D", 10);
        g.addRoad("D", "C", 1);

        DijkstraResult result = g.dijkstra("A", "C");

        assertEquals(List.of("A", "B", "C"), result.getPath());
        assertEquals(2, result.getDistance());
    }

    @Test
    void testNoRoute() {
        Graph g = new Graph();
        g.addRoad("A", "B", 1);
        g.addRoad("D", "C", 1);

        assertThrows(RouteNotFoundException.class, () -> g.dijkstra("A", "D"));
    }

    @Test
    void testStartEnd() {
        Graph g = new Graph();
        g.addRoad("A", "B", 1);
        g.addRoad("D", "C", 1);

        DijkstraResult result = g.dijkstra("A", "A");
        assertEquals(List.of("A"), result.getPath());
        assertEquals(0, result.getDistance());
    }
}