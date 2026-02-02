package com.gridnine.testing;

import com.gridnine.testing.filter.ArrivalBeforeDepartureFilter;
import com.gridnine.testing.filter.DepartureBeforeNowFilter;
import com.gridnine.testing.filter.FlightFilter;
import com.gridnine.testing.filter.GroundTimeExceedsTwoHoursFilter;
import com.gridnine.testing.service.FlightFilterServiceImpl;
import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FlightFilterServiceImplTest {
    @Test
    @DisplayName("Метод возвращает только перелёты, удовлетворяющие всем переданным фильтрам")
    void filterFlights() {
        FlightFilterServiceImpl flightFilterServiceImpl = new FlightFilterServiceImpl();
        Flight flight1 = new Flight(List.of(
                new Segment(LocalDateTime.now().minusDays(1), LocalDateTime.now())
        ));
        Flight flight2 = new Flight(List.of(
                new Segment(LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2))
        ));
        Flight flight3 = new Flight(List.of(
                new Segment(LocalDateTime.now(), LocalDateTime.now().minusHours(1))
        ));
        Flight flight4 = new Flight(List.of(
                new Segment(LocalDateTime.now(), LocalDateTime.now().plusHours(2)),
                new Segment(LocalDateTime.now().plusHours(5), LocalDateTime.now().plusHours(6))
        ));
        List<Flight> flights = List.of(flight1, flight2, flight3, flight4);
        FlightFilter filers = new ArrivalBeforeDepartureFilter()
                .and(new DepartureBeforeNowFilter())
                .and(new GroundTimeExceedsTwoHoursFilter());

        List<Flight> result = flightFilterServiceImpl.filterFlights(flights, filers);
        assertEquals(1, result.size());
        assertEquals(flight2, result.get(0));
    }
}