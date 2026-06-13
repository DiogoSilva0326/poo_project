package pt.estg.poo.inem.management;

import pt.estg.poo.inem.domain.AppVehicle;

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

    //Métodos de acesso
    public AppVehicle[] getVehicles(){
        return vehicles;
    }

    public int getVehiclesCount(){
        return vehicleCount;
    }

    //Métodos CRUD

    

}
