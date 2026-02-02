package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GroundTimeExceedsTwoHoursFilterTest {
    @Test
    @DisplayName("Фильтр отклоняет перелет, если суммарное время на земле превышает два часа")
    public void groundTimeExceedsTwoHours(){
        Flight flight = new Flight(List.of(
                new Segment(LocalDateTime.now(), LocalDateTime.now().plusHours(1)),
                new Segment(LocalDateTime.now().plusHours(4), LocalDateTime.now().plusHours(5))
        ));
        GroundTimeExceedsTwoHoursFilter filter = new GroundTimeExceedsTwoHoursFilter();
        assertFalse(filter.test(flight));
    }

    @Test
    @DisplayName("Перелёт проходит фильтрацию, если суммарное время на земле не превышает два часа")
    public void groundTimeDoesNotExceedsTwoHours(){
        Flight flight = new Flight(List.of(
                new Segment(LocalDateTime.now(), LocalDateTime.now().plusHours(1)),
                new Segment(LocalDateTime.now().plusHours(2), LocalDateTime.now().plusHours(3))
        ));

        GroundTimeExceedsTwoHoursFilter filter = new GroundTimeExceedsTwoHoursFilter();
        assertTrue(filter.test(flight));
    }
}