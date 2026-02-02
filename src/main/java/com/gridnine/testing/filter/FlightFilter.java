package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;

import java.util.function.Predicate;

public interface FlightFilter extends Predicate<Flight> {
    default FlightFilter and(FlightFilter other) {
        return flight -> this.test(flight) && other.test(flight);
    }

    default FlightFilter or(FlightFilter other) {
        return flight -> this.test(flight) || other.test(flight);
    }

    default FlightFilter negateFilter() {
        return flight -> !this.test(flight);
    }
}
