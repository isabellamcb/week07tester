package utec.dto;

import jakarta.validation.constraints.NotNull;

public class FlightBookingDTO {

    @NotNull
    private Long flightId;

    public FlightBookingDTO() {}

    public FlightBookingDTO(Long flightId) {
        this.flightId = flightId;
    }

    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }
}
