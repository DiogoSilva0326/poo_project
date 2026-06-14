package pt.estg.poo.inem.management;

import pt.estg.poo.inem.domain.AppVehicle;
import pt.estg.poo.inem.domain.InemMission;

public class VehicleManager {
    //Atributos
    private AppVehicle[] vehicles;
    private int vehicleCount;
    private int capacity = 10;

    //Construtor
    public VehicleManager(){
        this.vehicles = new AppVehicle[capacity];
        this.vehicleCount = 0;
    }

    public int getVehiclesCount(){
        return vehicleCount;
    }

    //Métodos CRUD
        public AppVehicle[] getVehicles(){
        AppVehicle[] currentVehicles = new AppVehicle[vehicleCount];
        for (int i=0 ; i< vehicleCount; i++){
            currentVehicles[i] = vehicles[i];
        }       
        return currentVehicles;
    }

    private void resizeVehicles(){
        AppVehicle[] newArray = new AppVehicle[vehicles.length * 2];
        for (int i=0; i< vehicles.length; i++){
            newArray[i] = vehicles[i];
        }

        this.vehicles = newArray;
    }

    public boolean addVehicle(AppVehicle v){

        if (v == null) {
            throw new IllegalArgumentException("Não é possível adicionar um veículo nulo.");
        }

        if (vehicleCount == vehicles.length){
            resizeVehicles();
        }

        for (int i=0; i< vehicleCount ; i++){
            if (vehicles[i].getId() == v.getId()){
                return false;
            }
        }
        vehicles[vehicleCount ++] = v;
        return true;
    }

    public boolean removeVehicle(AppVehicle v){
        if (v == null) {
            throw new IllegalArgumentException("O veiculo a remover não pode ser nulo.");
        }

        for (int i=0; i< vehicleCount; i++){
            if (vehicles[i].getId() == v.getId()){
                vehicles[i] = vehicles[vehicleCount - 1];
                vehicles[vehicleCount - 1] = null;
                vehicleCount--;
                return true;
            }
        }
        return false;
    }

    
    public boolean updateVehicle(String vehicleString, AppVehicle updVehicle){
        if (updVehicle == null) {
            throw new IllegalArgumentException("O veículo atualizado não pode ser nulo.");
        }

        for (int i=0; i<vehicleCount; i++){

            if (vehicles[i].getId().equals(vehicleString)){
                // Atualiza o veiculo no array
                vehicles[i] = updVehicle;
                return true;
            }

        }
        return false;
    }

    //Métodos

    public AppVehicle[] incorporateVehicles(int year){

        AppVehicle[] result = new AppVehicle[vehicleCount];
        int count = 0;

        for(int i = 0 ; i < vehicleCount; i++){
            if (vehicles[i].getIncorporationDate().getYear() == year) {
                result[count++] = vehicles[i];
            }
        }

        return result;
    }

    public InemMission[] vehicleEmergencyReport(String id){

        for(int i = 0; i < vehicleCount ; i++){
            if (vehicles[i].getId().equals(id)) {
                System.out.println(vehicles[i].getMissions());
            }
        }
        return null;
    }

    

}
