package com.gridnine.testing.service;

import com.gridnine.testing.filter.FlightFilter;
import com.gridnine.testing.model.Flight;

import java.util.List;

public class FlightFilterServiceImpl implements FlightFilterService {
    @Override
    public List<Flight> filterFlights(List<Flight> flights, FlightFilter filters) {
        return flights.stream().filter(filters).toList();
    }
}
