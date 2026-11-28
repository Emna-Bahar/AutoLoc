package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.domain.Paiement;

import java.util.List;

public interface IPaiementServices {
    Paiement create(Paiement paiement);
    Paiement getPaiement(Long id);
    List<Paiement> getPaiements();
    Paiement updatePaiement(Paiement paiement, Long id);
    void deletePaiement(Long id);
}
