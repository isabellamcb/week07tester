package utec.dto;

public class NewFlightRequestDTO {
    private String airlineName;
    private String flightNumber;
    private String estDepartureTime; // ISO8601
    private String estArrivalTime;   // ISO8601
    private Integer availableSeats;

    public NewFlightRequestDTO() {}

    public NewFlightRequestDTO(String airlineName, String flightNumber,
                               String estDepartureTime, String estArrivalTime,
                               Integer availableSeats) {
        this.airlineName = airlineName;
        this.flightNumber = flightNumber;
        this.estDepartureTime = estDepartureTime;
        this.estArrivalTime = estArrivalTime;
        this.availableSeats = availableSeats;
    }

    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getEstDepartureTime() { return estDepartureTime; }
    public void setEstDepartureTime(String estDepartureTime) { this.estDepartureTime = estDepartureTime; }

    public String getEstArrivalTime() { return estArrivalTime; }
    public void setEstArrivalTime(String estArrivalTime) { this.estArrivalTime = estArrivalTime; }

    public Integer getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(Integer availableSeats) { this.availableSeats = availableSeats; }
}
