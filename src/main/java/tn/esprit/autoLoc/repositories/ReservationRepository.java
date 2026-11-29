package tn.esprit.autoLoc.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoLoc.entities.Reservation;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("SELECT r FROM Reservation r JOIN r.client Client where Client.idClient= :idClient")
    List<Reservation> getReservationByClient(Long idAgnece);

    @Query("SELECT count(r) FROM Reservation r group by r.client")
    List<Object[]> countReservationsByClient();
}
