package pt.estg.poo.inem.interfaces;

import pt.estg.poo.inem.domain.AppVehicle;
import pt.estg.poo.inem.domain.InemMission;
import pt.estg.poo.inem.domain.TeamMember;
import pt.estg.poo.inem.dto.ContextStatsDTO;
import pt.estg.poo.inem.dto.MissionTypeStatsDTO;

public interface IMissionManager {
    // CRUD Base Obrigatório
    boolean addMission(InemMission m, AppVehicle v);
    boolean removeMission(InemMission m);
    // Para atualizar uma missão de forma limpa, substituímos a antiga pela nova
    boolean updateMission(InemMission oldMission, InemMission updatedMission);
    
    // Consultas Gerais
    InemMission[] getAllMissions();
    
    // Requisitos Específicos do Enunciado
    InemMission[] getMissionReportForVehicle(AppVehicle v);
    MissionTypeStatsDTO[] getAverageMissionsPerVehicleAndType();
    ContextStatsDTO getNationalVsInternationalStats(AppVehicle v);
    InemMission[] getMissionsByTeamMember(TeamMember m);
}