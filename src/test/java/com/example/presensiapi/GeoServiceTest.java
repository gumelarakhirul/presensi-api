package com.example.presensiapi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GeoServiceTest {
    private final GeoService geo = new GeoService();

    @Test
    void acceptsInteriorPointInLatitudeLongitudeOrder() {
        assertTrue(geo.isInside(-6.3490, 107.1494));
        assertFalse(geo.isInside(107.1494, -6.3490));
    }

    @Test
    void includesTheBoundaryVertex() {
        assertTrue(geo.isInside(-6.348360, 107.147450));
    }

    @Test
    void rejectsPointOutsideThePolygon() {
        assertFalse(geo.isInside(-6.3600, 107.1494));
    }
}
