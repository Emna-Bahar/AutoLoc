package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.domain.Employe;

import java.util.List;

public interface IEmployeServices {
    Employe create(Employe employe);
    Employe getEmploye(Long id);
    List<Employe> getEmployes();
    Employe updateEmploye(Employe employe, Long id);
    void deleteEmploye(Long id);
}
