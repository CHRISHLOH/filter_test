package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArrivalBeforeDepartureFilterTest {
    @Test
    @DisplayName("Фильтр исключает перелеты, если дата прилёта раньше даты вылета")
    void departureBeforeTheDepartureTime() {
        Segment segment = new Segment(
                LocalDateTime.now().plusHours(1),
                LocalDateTime.now().minusHours(2)
        );
        Flight flight = new Flight(List.of(segment));
        ArrivalBeforeDepartureFilter filter = new ArrivalBeforeDepartureFilter();
        assertFalse(filter.test(flight));
    }

    @Test
    @DisplayName("Перелёт проходит фильтрацию, если дата прилёта позже даты вылета")
    void departureAfterTheDepartureTime() {
        Segment segment = new Segment(
                LocalDateTime.now().plusHours(1),
                LocalDateTime.now().plusHours(2)
        );
        Flight flight = new Flight(List.of(segment));
        ArrivalBeforeDepartureFilter filter = new ArrivalBeforeDepartureFilter();
        assertTrue(filter.test(flight));
    }
}