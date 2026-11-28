package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.domain.Maintenance;

import java.util.List;

public interface IMaintenanceServices {
    Maintenance create(Maintenance maintenance);
    Maintenance getMaintenance(Long id);
    List<Maintenance> getMaintenances();
    Maintenance updateMaintenance(Maintenance maintenance, Long id);
    void deleteMaintenance(Long id);
}
