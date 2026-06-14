package pt.estg.poo.inem.management;
import pt.estg.poo.inem.domain.MedicalTeam;

public class TeamManager {
    //Atributos
    private MedicalTeam[] teams;
    private int teamCount;
    private int capacity = 10;

    //Construtor
    public TeamManager(){
        this.teams = new MedicalTeam[capacity];
        this.teamCount = 0;
    }

    public int getTeamsCount(){
        return teamCount;
    }

    
    public MedicalTeam[] getMedicalTeams(){
        MedicalTeam[] currentMedicalTeams = new MedicalTeam[teamCount];
        for(int i = 0; i < teams.length ; i++){
            currentMedicalTeams[i] = teams[i];
        }
        return currentMedicalTeams;
    }

    private void resizeTeams(){
        MedicalTeam[] newArray = new MedicalTeam[teams.length * 2];

        for(int i = 0 ; i < teams.length; i ++){
            newArray[i] = teams[i];
        }

        this.teams = newArray;
    }

    public boolean addMission(MedicalTeam mt){
        if (mt == null) {
            throw new IllegalArgumentException("Não é possível adicionar uma equipa nula.");
        }

        if (teamCount == teams.length) {
            resizeTeams();
        }  
        
        for(int i = 0 ; i < teamCount ; i++){
            if (teams[i].getTeamId() == mt.getTeamId()) {
                return false;
            }
        }

        teams[teamCount ++ ] = mt;
        return true;
    }

    public boolean removeMission(MedicalTeam mt){
        if (mt == null) {
            throw new IllegalArgumentException("A equipa a remover não pode ser nula.");
        }

        for (int i=0; i< teamCount; i++){
            if (teams[i].getTeamId() == mt.getTeamId()){
                teams[i] = teams[teamCount - 1];
                teams[teamCount - 1] = null;
                teamCount--;
                return true;
            }
        }
        return false;
    }

    
    public boolean updateMission(String teamId, MedicalTeam updTeam){
        if (updTeam == null) {
            throw new IllegalArgumentException("A equipa atualizada não pode ser nula.");
        }

        for (int i=0; i< teamCount; i++){
            
            if (teams[i].getTeamId() == teamId){
                // Atualiza o veiculo no array
                teams[i] = updTeam;
                return true;
            }

        }
        return false;
    }

}
