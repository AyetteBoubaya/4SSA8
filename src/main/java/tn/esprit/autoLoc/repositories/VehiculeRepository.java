package tn.esprit.autoLoc.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoLoc.entities.Vehicule;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findVehiculeByMarque(String marque);
    List<Vehicule> findByCategorie(String categorie);


    @Query("select v from Vehicule v join v.agence Agence where Agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(Long idAgence);

    @Query("select count(v) from Vehicule v group by v.agence")
    List<Object[]> countVehiculesByAgence();
}
