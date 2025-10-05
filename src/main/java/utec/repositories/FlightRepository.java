package utec.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import utec.api.Flight;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
}
