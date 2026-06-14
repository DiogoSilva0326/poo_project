package pt.estg.poo.inem.interfaces;

import pt.estg.poo.inem.domain.MedicalTeam;

public interface ITeamManager {
    boolean addTeam(MedicalTeam t);
    MedicalTeam getTeamById(String teamId);
    boolean updateTeam(String teamId, MedicalTeam updatedTeam);
    boolean removeTeam(String teamId);
    
    MedicalTeam[] getAllTeams();
}
