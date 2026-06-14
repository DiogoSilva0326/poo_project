package pt.estg.poo.inem.interfaces;

public interface IFileHandler {
    // Passamos o Object (que será a nossa Facade) para guardar o sistema todo
    boolean saveDataToFile(String filename, Object systemFacade);
    Object loadDataFromFile(String filename);
}