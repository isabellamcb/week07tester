package utec.api;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "flights", uniqueConstraints = @UniqueConstraint(columnNames = "flight_number"))
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    @Column(name = "flight_number", nullable = false, unique = true)
    private String flightNumber;

    @Column(nullable = false)
    private String origin;

    @Column(nullable = false)
    private String destination;

    // CAMPOS NUEVOS para el tester
    @Column(name = "airline_name")
    private String airlineName;

    @Column(name = "est_departure_time")
    private String estDepartureTime;

    @Column(name = "est_arrival_time")
    private String estArrivalTime;

    @Column(name = "available_seats")
    private Integer availableSeats;

    public Flight() {}

    public Flight(Long id, String flightNumber, String origin, String destination) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }

    public String getEstDepartureTime() { return estDepartureTime; }
    public void setEstDepartureTime(String estDepartureTime) { this.estDepartureTime = estDepartureTime; }

    public String getEstArrivalTime() { return estArrivalTime; }
    public void setEstArrivalTime(String estArrivalTime) { this.estArrivalTime = estArrivalTime; }

    public Integer getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(Integer availableSeats) { this.availableSeats = availableSeats; }
}