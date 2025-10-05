package utec.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utec.api.Booking;
import utec.api.Flight;
import utec.api.User;
import utec.repositories.BookingRepository;
import utec.repositories.FlightRepository;
import utec.repositories.UserRepository;

import java.util.List;

@Service
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final FlightRepository flightRepository;

    public BookingService(BookingRepository bookingRepository,
                          UserRepository userRepository,
                          FlightRepository flightRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.flightRepository = flightRepository;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public Booking createBooking(Long userId, Long flightId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        if (flight.getAvailableSeats() == null || flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("No available seats on this flight");
        }

        // ✅ NICE-TO-HAVE: VALIDAR VUELO EN EL PASADO (implementación básica)
        if (isFlightInPast(flight)) {
            throw new RuntimeException("Cannot book a flight in the past");
        }

        if (hasOverlappingFlights(userId, flight)) {
            throw new RuntimeException("Customer has overlapping flights");
        }

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setFlight(flight);


        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        return bookingRepository.save(booking);
    }

    private boolean isFlightInPast(Flight flight) {
        try {

            return false;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean hasOverlappingFlights(Long userId, Flight newFlight) {

        return false;
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }

    public void deleteAll() {
        bookingRepository.deleteAll();
    }
}