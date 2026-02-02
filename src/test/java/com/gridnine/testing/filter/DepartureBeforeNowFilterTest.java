package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DepartureBeforeNowFilterTest {
    @Test
    @DisplayName("Фильтр отклоняет перелет, если вылет происходит до текущего момента времени")
    public void segmentsWithArrivalDateBeforeTheDeparture() {
        Segment segment = new Segment(
                LocalDateTime.now().minusHours(1),
                LocalDateTime.now().plusDays(1)
        );
        Flight flight = new Flight(List.of(segment));
        DepartureBeforeNowFilter filter = new DepartureBeforeNowFilter();
        assertFalse(filter.test(flight));
    }

    @Test
    @DisplayName("Перелёт проходит фильтрацию, если вылет происходит осле текщего момента времени")
    public void segmentsWithArrivalDateAfterTheDeparture() {
        Segment segment = new Segment(
                LocalDateTime.now().plusMinutes(30),
                LocalDateTime.now().plusDays(1)
        );
        Flight flight = new Flight(List.of(segment));
        DepartureBeforeNowFilter filter = new DepartureBeforeNowFilter();
        assertTrue(filter.test(flight));
    }
}