package utec.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utec.services.BookingService;
import utec.services.FlightService;
import utec.services.UserService;
import com.fasterxml.jackson.annotation.JsonFormat;
@RestController
@RequestMapping("/cleanup")
class cleanupController {
    private final FlightService flightService;
    private final UserService userService;
    private final BookingService bookingService;

    public cleanupController(FlightService flightService, UserService userService, BookingService bookingService) {
        this.flightService = flightService;
        this.userService = userService;
        this.bookingService = bookingService;
    }

    @DeleteMapping
    public ResponseEntity<String> cleanup() {
        bookingService.deleteAll();
        flightService.deleteAll();
        userService.deleteAll();
        return ResponseEntity.ok("Base de datos limpiada correctamente");
    }
}