package utec.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utec.api.Flight;
import utec.services.FlightService;
import utec.services.BookingService;
import utec.api.Booking;

import java.util.List;
import java.util.Map;
import java.time.LocalDateTime;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/flights")
public class FlightController {
    private final FlightService flightService;
    private final BookingService bookingService;
    private static final Pattern FLIGHT_NUMBER_PATTERN = Pattern.compile("^[A-Z]{2,3}[0-9]{3}$");

    public FlightController(FlightService flightService, BookingService bookingService) {
        this.flightService = flightService;
        this.bookingService = bookingService;
    }

    @PostMapping("/book")
    public ResponseEntity<?> bookFlight(@RequestBody Map<String, String> bookingRequest) {
        try {
            String flightIdStr = bookingRequest.get("flightId");
            if (flightIdStr == null) {
                return ResponseEntity.badRequest().body("flightId is required");
            }

            Long flightId = Long.parseLong(flightIdStr);
            Long userId = 1L;

            Booking booking = bookingService.createBooking(userId, flightId);

            return ResponseEntity.ok(Map.of(
                    "id", String.valueOf(booking.getId()),
                    "customerId", String.valueOf(booking.getUser().getId()),
                    "flightId", String.valueOf(booking.getFlight().getId())
            ));

        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body("Invalid flightId format");
        } catch (RuntimeException e) {
            if (e.getMessage().contains("No available seats")) {
                return ResponseEntity.badRequest().body(e.getMessage());
            }
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating booking");
        }
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<String> getBooking(@PathVariable Long id) {
        try {
            Booking booking = bookingService.getBookingById(id);

            StringBuilder json = new StringBuilder();
            json.append("{");
            json.append("\"id\":").append(booking.getId()).append(",");
            json.append("\"bookingDate\":\"").append(LocalDateTime.now().withNano(0)).append("\",");
            json.append("\"flightId\":").append(booking.getFlight().getId()).append(",");
            json.append("\"flightNumber\":\"").append(booking.getFlight().getFlightNumber()).append("\",");
            json.append("\"customerId\":").append(booking.getUser().getId()).append(",");
            json.append("\"customerFirstName\":\"").append(booking.getUser().getFirstName()).append("\",");
            json.append("\"customerLastName\":\"").append(booking.getUser().getLastName()).append("\"");
            json.append("}");

            return ResponseEntity.ok()
                    .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                    .body(json.toString());
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/create-many")
    public ResponseEntity<?> createManyFlights(@RequestBody Map<String, List<Flight>> request) {
        try {
            List<Flight> flights = request.get("inputs");
            if (flights == null) {
                return ResponseEntity.badRequest().body("Inputs field is required");
            }

            new Thread(() -> {
                for (Flight flight : flights) {
                    try {
                        // Aplicar validaciones básicas
                        if (flight.getOrigin() == null || flight.getOrigin().trim().isEmpty()) {
                            flight.setOrigin("Unknown");
                        }
                        if (flight.getDestination() == null || flight.getDestination().trim().isEmpty()) {
                            flight.setDestination("Unknown");
                        }
                        flightService.saveFlight(flight);
                        System.out.println("Created flight: " + flight.getFlightNumber());
                    } catch (Exception e) {
                        // Continuar con los siguientes vuelos si hay error
                        System.err.println("Error creating flight " + flight.getFlightNumber() + ": " + e.getMessage());
                    }
                }
            }).start();

            return ResponseEntity.status(201).body(Map.of(
                    "message", "Flight creation process started",
                    "count", flights.size()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<Flight> getAllFlights() {
        return flightService.getAllFlights();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable Long id) {
        return flightService.getFlightById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchFlights(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName,
            @RequestParam(required = false) String estDepartureTimeFrom,
            @RequestParam(required = false) String estDepartureTimeTo) {

        try {
            List<Flight> allFlights = flightService.getAllFlights();
            List<Flight> filteredFlights = allFlights.stream()
                    .filter(flight -> {
                        boolean matches = true;

                        if (flightNumber != null && !flightNumber.trim().isEmpty()) {
                            matches = matches && flight.getFlightNumber() != null &&
                                    flight.getFlightNumber().toLowerCase().contains(flightNumber.toLowerCase());
                        }

                        if (airlineName != null && !airlineName.trim().isEmpty()) {
                            matches = matches && flight.getAirlineName() != null &&
                                    flight.getAirlineName().toLowerCase().contains(airlineName.toLowerCase());
                        }

                        if (estDepartureTimeFrom != null && !estDepartureTimeFrom.trim().isEmpty()) {
                            matches = matches && flight.getEstDepartureTime() != null &&
                                    flight.getEstDepartureTime().compareTo(estDepartureTimeFrom) >= 0;
                        }

                        if (estDepartureTimeTo != null && !estDepartureTimeTo.trim().isEmpty()) {
                            matches = matches && flight.getEstDepartureTime() != null &&
                                    flight.getEstDepartureTime().compareTo(estDepartureTimeTo) <= 0;
                        }

                        return matches;
                    })
                    .collect(Collectors.toList());

            return ResponseEntity.ok(filteredFlights);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/create")
    public ResponseEntity<?> createFlight(@RequestBody Flight flight) {
        try {
            if (flight.getFlightNumber() == null || flight.getFlightNumber().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Flight number is required");
            }

            if (!FLIGHT_NUMBER_PATTERN.matcher(flight.getFlightNumber()).matches()) {
                return ResponseEntity.badRequest().body("Invalid flight number format");
            }

            if (flight.getAvailableSeats() != null && flight.getAvailableSeats() <= 0) {
                return ResponseEntity.badRequest().body("Available seats must be greater than 0");
            }

            if (flight.getOrigin() == null || flight.getOrigin().trim().isEmpty()) {
                flight.setOrigin("Unknown");
            }
            if (flight.getDestination() == null || flight.getDestination().trim().isEmpty()) {
                flight.setDestination("Unknown");
            }

            Flight savedFlight = flightService.saveFlight(flight);
            return ResponseEntity.status(201).body(savedFlight);
        } catch (Exception e) {
            if (e.getMessage() != null && e.getMessage().contains("Unique index or primary key violation")) {
                return ResponseEntity.badRequest().body("Flight number already exists");
            }
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping
    public Flight createFlightAlternative(@RequestBody Flight flight) {
        return flightService.saveFlight(flight);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlight(@PathVariable Long id) {
        flightService.deleteFlight(id);
        return ResponseEntity.noContent().build();
    }
}