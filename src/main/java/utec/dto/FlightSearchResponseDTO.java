package utec.dto;

import java.util.List;

public class FlightSearchResponseDTO {
    private List<FlightResult> results;

    public FlightSearchResponseDTO() {}
    public FlightSearchResponseDTO(List<FlightResult> results) {
        this.results = results;
    }

    public List<FlightResult> getResults() { return results; }
    public void setResults(List<FlightResult> results) { this.results = results; }

    // Clase interna para cada resultado
    public static class FlightResult {
        private String airlineName;
        private String flightNumber;
        private String estDepartureTime;
        private String estArrivalTime;
        private Integer availableSeats;

        public FlightResult() {}

        public FlightResult(String airlineName, String flightNumber,
                            String estDepartureTime, String estArrivalTime,
                            Integer availableSeats) {
            this.airlineName = airlineName;
            this.flightNumber = flightNumber;
            this.estDepartureTime = estDepartureTime;
            this.estArrivalTime = estArrivalTime;
            this.availableSeats = availableSeats;
        }

        // Getters & Setters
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
}
