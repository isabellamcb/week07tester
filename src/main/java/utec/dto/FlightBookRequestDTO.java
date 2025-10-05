package utec.dto;

public class FlightBookRequestDTO {
    private Long flightId;

    public FlightBookRequestDTO() {}

    public FlightBookRequestDTO(Long flightId) {
        this.flightId = flightId;
    }

    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }
}
