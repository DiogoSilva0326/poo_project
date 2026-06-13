package pt.estg.poo.inem.domain;

<<<<<<< HEAD
import java.time.LocalDateTime;

import pt.estg.poo.inem.Enums.LifeSupportLevel;

public class Ambulance extends AppVehicle {
    //Atributos
    private String licensePlate; //Matricula da Ambulancia
    private int stretcherCapacity; //Capacidade de Macas
    private LifeSupportLevel lifeSupportLevel; // Nivel de suporte de vida

    //Construtor
    public Ambulance(String manufacturer, LocalDateTime incorporationDate, LocalDateTime lastInspectionDate, LocalDateTime nextInspectionDate, double weight, double maxSpeed, String licensePlate, int stretcherCapacity, LifeSupportLevel lifeSupportLevel){
        super(manufacturer, incorporationDate, lastInspectionDate, nextInspectionDate, weight, maxSpeed);
=======
import java.time.LocalDate;

public class Ambulance extends AppVehicle {
    private String licensePlate;
    private int stretcherCapacity;
    private String lifeSupportLevel;

    public Ambulance(String manufacturer, LocalDate incorporationDate, double maxSpeed, LocalDate lastInspectionDate, LocalDate nextInspectionDate, double weight, boolean isOperational, String licensePlate, int stretcherCapacity, String lifeSupportLevel) {
        super(manufacturer, incorporationDate, maxSpeed, lastInspectionDate, nextInspectionDate, weight, isOperational);
>>>>>>> main
        this.licensePlate = licensePlate;
        this.stretcherCapacity = stretcherCapacity;
        this.lifeSupportLevel = lifeSupportLevel;
    }

<<<<<<< HEAD
    //Métodos de Acesso

    /**
     * Devolve a matricula da ambulancia.
     * 
     * @return (matricula).
    */
    public String getLicensePlate(){
        return licensePlate;
    }

    /**
     * Devolve a capacidade de macas.
     * 
     * @return (capacidade de macas).
    */
    public int getStretcherCapacity(){
        return stretcherCapacity;
    }

    /**
     * Devolve o tipo de nivel do suporte de vida.
     * 
     * @return (nivel).
    */
    public LifeSupportLevel getLifeSupportLevel(){
        return lifeSupportLevel;
    }

    /**
     * Devolve uma apresentação textual da ambulancia
     * 
     * 
     * @return representação textual da ambulancia
    */
    @Override
    public String toString(){
        return "\n Matricula: " + getLicensePlate() +
               "\n Capacidade de Macas: " + getStretcherCapacity() +
               "\n Nivel do Suporte de Vida: " + getLifeSupportLevel();
=======
    @Override
    public String getId(){
        return this.licensePlate;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public int getStretcherCapacity() {
        return stretcherCapacity;
    }

    public String getLifeSupportLevel() {
        return lifeSupportLevel;
    }

    @Override
    public String toString() {
        return "Ambulância [" + licensePlate + "] - Suporte: " + lifeSupportLevel + " | " + super.toString();
>>>>>>> main
    }
}
