package com.dsacademy.service;

import com.dsacademy.execption.DuplicateItemException;
import com.dsacademy.execption.OverweightException;
import com.dsacademy.execption.VolumeExceededException;
import com.dsacademy.model.Item;
import com.dsacademy.model.Track;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TrackServiceTest {

    TrackService service = new TrackService();

    private Item item(int id) {
        return new Item(id, 1.0, "test", 10.0, 1.0);
    }

    private Track track(double loadCapacity, double maxVolume) {
        return new Track("truck", loadCapacity, maxVolume,
                0,   // currentVolume
                0,   // currentLoad
                0);  // fullCostItem
    }
    @Test
    void testAddItem() {
        Track track = track(10, 10);

        service.addItem(item(1), track);

        assertEquals(1, track.getItemList().size());
        assertEquals(1.0, track.getCurrentLoad());
        assertEquals(1.0, track.getCurrentVolume());
    }

    @Test
    void testAddItemDuplicate() {
        Track track = track(10, 10);
        track.getItemList().add(item(1));

        assertThrows(DuplicateItemException.class,
                () -> service.addItem(item(1), track));
    }

    @Test
    void testAddItemOverweight() {
        Track track = track(1, 10);

        Item overweight = new Item(2, 5, "x", 10, 1);

        assertThrows(OverweightException.class,
                () -> service.addItem(overweight, track));
    }

    @Test
    void testAddItemVolumeExceeded() {
        Track track = track(10, 1);

        Item tooBig = new Item(2, 1, "x", 10, 5);

        assertThrows(VolumeExceededException.class,
                () -> service.addItem(tooBig, track));
    }

    @Test
    void testDuplicatesThrows() {
        Track track = track(20, 20);
        track.getItemList().add(item(1)); // дубликат будет найден

        List<Item> source = List.of(
                item(1), // дубликат
                item(2)
        );

        assertThrows(DuplicateItemException.class,
                () -> service.addAllItem(source, track));
    }

    @Test
    void testAddAllItem() {
        Track track = track(100, 100);

        List<Item> source = List.of(
                item(1),
                item(2),
                item(3)
        );

        assertDoesNotThrow(() -> service.addAllItem(source, track));

        assertEquals(3, track.getItemList().size());
        assertEquals(3.0, track.getCurrentLoad());
        assertEquals(3.0, track.getCurrentVolume());
        assertEquals(30.0, track.getFullCostItem());
    }

    @Test
    void testLoadTrackOptimally() {
        Track track = track(100, 100);

        List<Item> source = List.of(
                new Item(1, 10, "A", 100, 10), // eff = 5
                new Item(2, 1,  "B", 20, 1),   // eff = 10 (best)
                new Item(3, 5,  "C", 30, 5)    // eff = 3
        );

        service.loadTrackOptimally(source, track);

        assertEquals(3, track.getItemList().size());
    }

    @Test
    void testLoadTrackOptimallyNull() {
        assertThrows(IllegalArgumentException.class,
                () -> service.loadTrackOptimally(null, track(10, 10)));

        assertThrows(IllegalArgumentException.class,
                () -> service.loadTrackOptimally(List.of(item(1)), null));
    }
}