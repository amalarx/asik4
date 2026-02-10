package com.example.airlinerest.repository;

import com.example.airlinerest.model.Flight;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FlightRepository {

    private final JdbcTemplate jdbc;

    public FlightRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Flight> mapper = (rs, rowNum) -> {
        Flight f = new Flight();
        f.flightNumber = rs.getString("flight_number");
        f.destination = rs.getString("destination");
        f.seats = rs.getInt("seats");
        return f;
    };

    public List<Flight> findAll() {
        return jdbc.query("SELECT * FROM public.flight", mapper);
    }

    public List<Flight> findByDestination(String dest) {
        return jdbc.query(
                "SELECT * FROM public.flight WHERE destination ILIKE ?",
                mapper,
                dest
        );
    }

    public int insert(Flight f) {
        return jdbc.update(
                "INSERT INTO public.flight(flight_number, destination, seats) VALUES (?, ?, ?)",
                f.flightNumber, f.destination, f.seats
        );
    }

    public int update(String flightNumber, Flight f) {
        return jdbc.update(
                "UPDATE public.flight SET destination=?, seats=? WHERE flight_number=?",
                f.destination, f.seats, flightNumber
        );
    }

    public int delete(String flightNumber) {
        return jdbc.update(
                "DELETE FROM public.flight WHERE flight_number=?",
                flightNumber
        );
    }
}
