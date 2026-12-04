package org.example.autoloc.repositories;

import org.example.autoloc.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> retrieveReservationsByClient(@Param("idClient") Long idClient);

    //4
    // Nombre de réservations par client (JPQL, GROUP BY)
    @Query("SELECT c.idClient, c.nomClient, c.prenomClient, COUNT(r) FROM Reservation r JOIN r.client c GROUP BY c.idClient, c.nomClient, c.prenomClient")
    List<Object[]> countReservationsByClient();
}
