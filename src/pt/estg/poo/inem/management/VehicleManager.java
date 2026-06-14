package pt.estg.poo.inem.management;

import java.io.Serializable;
import java.time.LocalDate;

import pt.estg.poo.inem.domain.AppVehicle;
import pt.estg.poo.inem.interfaces.IVehicleManager;
import pt.estg.poo.inembase.EmergencyMission;

public class VehicleManager implements IVehicleManager, Serializable{
    private AppVehicle[] vehicles;
    private int vehicleCount;
    private static final int INITIAL_CAPACITY = 10;

    public VehicleManager() {
        this.vehicles = new AppVehicle[INITIAL_CAPACITY];
        this.vehicleCount = 0;
    }

    private void resizeArray() {
        AppVehicle[] newArray = new AppVehicle[vehicles.length * 2];
        for (int i = 0; i < vehicleCount; i++) {
            newArray[i] = vehicles[i];
        }
        this.vehicles = newArray;
    }

    @Override
    public boolean addVehicle(AppVehicle v) {
        if (v == null) {
            throw new IllegalArgumentException("O veículo não pode ser nulo.");
        }

        // Verifica duplicados pelo ID (matrícula ou registo de cauda)
        if (getVehicleById(v.getId()) != null) {
            return false; // Já existe um veículo com este ID
        }

        if (vehicleCount == vehicles.length) {
            resizeArray();
        }

        vehicles[vehicleCount++] = v;
        return true;
    }

    @Override
    public AppVehicle getVehicleById(String id) {
        if (id == null) {
            return null;
        }
        for (int i = 0; i < vehicleCount; i++) {
            if (vehicles[i].getId().equalsIgnoreCase(id)) {
                return vehicles[i];
            }
        }
        return null;
    }

    @Override
    public boolean updateVehicle(String id, AppVehicle newV) {
        if (id == null || newV == null) {
            return false;
        }
        for (int i = 0; i < vehicleCount; i++) {
            if (vehicles[i].getId().equalsIgnoreCase(id)) {
                vehicles[i] = newV;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean removeVehicle(String id) {
        if (id == null) {
            return false;
        }
        for (int i = 0; i < vehicleCount; i++) {
            if (vehicles[i].getId().equalsIgnoreCase(id)) {
                // A tua excelente lógica de Swap and Pop!
                vehicles[i] = vehicles[vehicleCount - 1];
                vehicles[vehicleCount - 1] = null;
                vehicleCount--;
                return true;
            }
        }
        return false;
    }

    @Override
    public AppVehicle[] getAllVehicles() {
        AppVehicle[] result = new AppVehicle[vehicleCount];
        for (int i = 0; i < vehicleCount; i++) {
            result[i] = vehicles[i];
        }
        return result;
    }

    // --- PESQUISAS AVANÇADAS (REQUISITOS DO ENUNCIADO) ---


}
