package pt.estg.poo.inem.management;

import pt.estg.poo.inem.domain.InemMission;

public class MissionManager {
    //Atributos
    private InemMission[] missions;
    private int missionsCount;
    private int capacity = 10;

    public MissionManager(){
        this.missions = new InemMission[capacity];
        this.missionsCount = 0;
    }

    public int getMissionsCount(){
        return missionsCount;
    }

    public InemMission[] getMissions(){
        InemMission[] currentMissions = new InemMission[missionsCount];
        for(int i = 0; i < missions.length ; i++){
            currentMissions[i] = missions[i];
        }
        return currentMissions;
    }

    private void resizeMissions(){
        InemMission[] newArray = new InemMission[missions.length * 2];

        for(int i = 0 ; i < missions.length; i ++){
            newArray[i] = missions[i];
        }

        this.missions = newArray;
    }

    public boolean addMission(InemMission m){
        if (m == null) {
            throw new IllegalArgumentException("Não é possível adicionar uma missão nula.");
        }

        if (missionsCount == missions.length) {
            resizeMissions();
        }  
        
        for(int i = 0 ; i < missionsCount ; i++){
            if (missions[i].getId() == m.getId()) {
                return false;
            }
        }

        missions[missionsCount ++ ] = m;
        return true;
    }

    public boolean removeMission(InemMission m){
        if (m == null) {
            throw new IllegalArgumentException("A missão a remover não pode ser nula.");
        }

        for (int i=0; i< missionsCount; i++){
            if (missions[i].getId() == m.getId()){
                missions[i] = missions[missionsCount - 1];
                missions[missionsCount - 1] = null;
                missionsCount--;
                return true;
            }
        }
        return false;
    }

    
    public boolean updateMission(int missionId, InemMission updMission){
        if (updMission == null) {
            throw new IllegalArgumentException("A missão atualizada não pode ser nula.");
        }

        for (int i=0; i< missionsCount; i++){
            
            if (missions[i].getId() == missionId){
                // Atualiza o veiculo no array
                missions[i] = updMission;
                return true;
            }

        }
        return false;
    }





}
