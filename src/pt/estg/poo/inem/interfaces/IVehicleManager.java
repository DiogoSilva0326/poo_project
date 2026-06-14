package pt.estg.poo.inem.interfaces;

import pt.estg.poo.inem.domain.AppVehicle;

public interface IVehicleManager {
    boolean addVehicle(AppVehicle v);
    AppVehicle getVehicleById(String id);
    boolean updateVehicle(String id, AppVehicle newV);
    boolean removeVehicle(String id);
    
    // Consultas Gerais e Obrigatórias
    AppVehicle[] getAllVehicles();
    
    // Requisitos Específicos do Enunciado
    AppVehicle[] getVehiclesIncorporatedInYear(int year);
    AppVehicle[] getVehiclesReachingEndOfLife(int yearsThreshold);
    AppVehicle[] getVehiclesWithMinMissionsInYear(int minMissions, int year);
    
}
