package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface IAgenceServices {
    Agence create(Agence agence);
    Agence getAgence(Long id);
    List<Agence> getAgences();
    Agence updateAgence(Agence agence, Long id);
    void deleteAgence(Long id);
}
