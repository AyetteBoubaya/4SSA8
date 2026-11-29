package tn.esprit.autoLoc.services;

import tn.esprit.autoLoc.entities.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    void supprimerVehicule(Long id);
    List<Vehicule> recupererVehicule();
    Vehicule modifierVehicule(Vehicule vehicule);
    void affectationEquipementAVehicule(Long idEquipement, Long idVehicule);
    void desaffectaterEquipementDeVehicule(Long idEquipement, Long idVehicule);
    List<Vehicule> recupererVehiculeByMarque(String marque);
    List<Vehicule> recupererVehiculeByAgence(Long idAgence);
    List<Object[]> calculerVehiculeParAgence();
}
