package utec.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utec.api.Booking;
import utec.services.BookingService;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @PostMapping("/create")
    public ResponseEntity<Object> createBooking(
            @RequestParam Long userId,
            @RequestParam Long flightId) {

        Booking booking = bookingService.createBooking(userId, flightId);

        return ResponseEntity.status(201).body(
                java.util.Map.of(
                        "id", String.valueOf(booking.getId()),
                        "userId", String.valueOf(booking.getUser().getId()),
                        "flightId", String.valueOf(booking.getFlight().getId())
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllBookings() {
        bookingService.deleteAll();
        return ResponseEntity.noContent().build();
    }
}
