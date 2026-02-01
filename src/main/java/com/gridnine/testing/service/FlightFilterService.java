package com.gridnine.testing.service;

import com.gridnine.testing.filter.FlightFilter;
import com.gridnine.testing.util.Flight;

import java.util.List;

public interface FlightFilterService {
    List<Flight> filterFlights(List<Flight> flights, FlightFilter filters);
}
