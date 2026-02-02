package com.gridnine.testing;

import com.gridnine.testing.filter.ArrivalBeforeDepartureFilter;
import com.gridnine.testing.filter.DepartureBeforeNowFilter;
import com.gridnine.testing.filter.FlightFilter;
import com.gridnine.testing.filter.GroundTimeExceedsTwoHoursFilter;
import com.gridnine.testing.service.FlightFilterServiceImpl;
import com.gridnine.testing.model.Flight;
import com.gridnine.testing.util.FlightBuilder;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Flight> flights = FlightBuilder.createFlights();

        FlightFilter arrivalBeforeDepartureFilter = new ArrivalBeforeDepartureFilter();
        FlightFilter departureBeforeNowFilter = new DepartureBeforeNowFilter();
        FlightFilter GroundTimeFilter = new GroundTimeExceedsTwoHoursFilter();

        FlightFilterServiceImpl filterService = new FlightFilterServiceImpl();

        System.out.println("Проверка 1");
        List<Flight> result1 = filterService.filterFlights(flights, arrivalBeforeDepartureFilter);
        result1.forEach(System.out::println);
        System.out.println("--------------------------------------");
        System.out.println("Проверка 2");
        List<Flight> result2 = filterService.filterFlights(flights, departureBeforeNowFilter);
        result2.forEach(System.out::println);
        System.out.println("--------------------------------------");
        System.out.println("Проверка 3");
        List<Flight> result3 = filterService.filterFlights(flights, GroundTimeFilter);
        result3.forEach(System.out::println);

    }
}
