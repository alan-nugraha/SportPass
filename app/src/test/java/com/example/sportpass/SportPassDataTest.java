package com.example.sportpass;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

public class SportPassDataTest {
    private static final long MINUTE = 60_000L;
    private static final long NOW = 1_000_000_000L;

    @Before
    public void setUp() {
        SportPassData.reset(NOW);
    }

    @Test
    public void billedHoursRoundsUpWithMinimumOne() {
        assertEquals(1, Rental.billedHours(0));
        assertEquals(1, Rental.billedHours(60 * MINUTE));
        assertEquals(2, Rental.billedHours(61 * MINUTE));
    }

    @Test
    public void borrowAndReturnUpdatesStockAndCost() {
        Equipment tennis = SportPassData.getEquipment().get(3);
        Rental r = SportPassData.borrow("tester", tennis, NOW);
        assertNotNull(r);
        assertEquals(5, tennis.getAvailable());

        SportPassData.returnRental(r, NOW + 90 * MINUTE);
        assertFalse(r.isActive());
        assertEquals(30000, r.getCost());
        assertEquals(6, tennis.getAvailable());
    }

    @Test
    public void cannotBorrowWhenOutOfStock() {
        Equipment skate = SportPassData.getEquipment().get(7);
        assertNotNull(SportPassData.borrow("a", skate, NOW));
        assertNull(SportPassData.borrow("b", skate, NOW));
        assertEquals(0, skate.getAvailable());
    }

    @Test
    public void cannotRemoveBorrowedUnits() {
        Equipment skate = SportPassData.getEquipment().get(7);
        assertTrue(skate.removeStock());
        assertFalse(skate.removeStock());
        assertEquals(1, skate.getTotal());
    }

    @Test
    public void userSeesOnlyOwnRentalsActiveFirst() {
        Equipment ball = SportPassData.getEquipment().get(4);
        Rental old = SportPassData.borrow("user", ball, NOW - 10 * MINUTE);
        SportPassData.returnRental(old, NOW);

        List<Rental> mine = SportPassData.getRentals("user");
        assertEquals(2, mine.size());
        assertTrue(mine.get(0).isActive());
        assertFalse(mine.get(1).isActive());
        for (Rental r : mine) assertEquals("user", r.getUsername());
        assertEquals(6, SportPassData.getRentals(null).size());
    }

    @Test
    public void formatsRupiah() {
        assertEquals("Rp 15.000", SportPassData.formatRupiah(15000));
    }
}
