package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.domain.Contrat;

import java.util.List;

public interface IContratServices {
    Contrat create(Contrat contrat);
    Contrat getContrat(Long id);
    List<Contrat> getContrats();
    Contrat updateContrat(Contrat contrat, Long id);
    void deleteContrat(Long id);
}
