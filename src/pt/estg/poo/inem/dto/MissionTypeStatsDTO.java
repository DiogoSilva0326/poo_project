package pt.estg.poo.inem.dto;

import pt.estg.poo.inem.Enums.EmergencyType;

public class MissionTypeStatsDTO {
    private String vehicleType;
    private EmergencyType type;
    private double averageMissions;

    public MissionTypeStatsDTO(String vehicleType, EmergencyType type, double averageMissions) {
        this.vehicleType = vehicleType;
        this.type = type;
        this.averageMissions = averageMissions;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public EmergencyType getType() {
        return type;
    }

    public double getAverageMissions() {
        return averageMissions;
    }

    @Override
    public String toString() {
        return "Estatística [Veículo: " + vehicleType + " | Tipo: " + type + " | Média: " + averageMissions + "]";
    }
}
