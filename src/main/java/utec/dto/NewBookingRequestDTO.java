package utec.dto;

public class NewBookingRequestDTO {
    private Long flightId;
    private Long userId;

    public NewBookingRequestDTO() {}

    public NewBookingRequestDTO(Long flightId, Long userId) {
        this.flightId = flightId;
        this.userId = userId;
    }

    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}
