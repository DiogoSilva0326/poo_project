package pt.estg.poo.inem;


import pt.estg.poo.inem.domain.Ambulance;
import pt.estg.poo.inem.domain.AppVehicle;
import pt.estg.poo.inem.domain.MedicalHelicopter;
import pt.estg.poo.inem.domain.RapidResponseCar;
import pt.estg.poo.inem.management.VehicleManager;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        
        System.out.println("=== INÍCIO DOS TESTES: VEHICLE MANAGER ===\n");
        
        // 1. Instanciar o nosso Gestor
        VehicleManager vManager = new VehicleManager();

        // 2. Criar Viaturas de Teste
        System.out.println("[*] A criar viaturas...");
        Ambulance amb1 = new Ambulance("Mercedes-Benz", LocalDate.of(2018, 5, 10), 160.0, 
                LocalDate.of(2023, 1, 10), LocalDate.of(2024, 1, 10), 
                3500.0, true, "AA-11-BB", 2, "Suporte Básico de Vida");

        MedicalHelicopter heli1 = new MedicalHelicopter("Airbus Helicopters", LocalDate.of(2020, 8, 15), 280.0, 
                LocalDate.of(2023, 6, 1), LocalDate.of(2024, 6, 1), 
                2500.0, true, "CS-HMA", 15000, 4);

        RapidResponseCar vmer1 = new RapidResponseCar("BMW", LocalDate.of(2018, 2, 20), 250.0, 
                LocalDate.of(2023, 10, 5), LocalDate.of(2024, 10, 5), 
                2000.0, true, "99-ZZ-99", true);

        // 3. Testar Inserção
        System.out.println("[*] A adicionar viaturas ao Gestor...");
        vManager.addVehicle(amb1);
        vManager.addVehicle(heli1);
        vManager.addVehicle(vmer1);
        
        // Testar segurança: Adicionar duplicado (mesma matrícula)
        boolean inseriuDuplicado = vManager.addVehicle(amb1);
        System.out.println(" -> Tentativa de adicionar ambulância duplicada. Sucesso? " + inseriuDuplicado + " (Devia ser false!)");

        // 4. Testar Listagem (Read)
        System.out.println("\n[*] Frota Atual:");
        imprimirArray(vManager.getAllVehicles());

        // 5. Testar Pesquisa e Filtros
        System.out.println("\n[*] A pesquisar viaturas incorporadas no ano de 2018:");
        imprimirArray(vManager.getVehiclesIncorporatedInYear(2018));

        System.out.println("\n[*] A pesquisar viaturas em fim de vida (com 5 ou mais anos):");
        imprimirArray(vManager.getVehiclesReachingEndOfLife(5));

        // 6. Testar Atualização (Update)
        System.out.println("\n[*] A atualizar o estado operacional do Helicóptero para FALSE...");
        MedicalHelicopter heliAtualizado = new MedicalHelicopter("Airbus Helicopters", LocalDate.of(2020, 8, 15), 280.0, 
                LocalDate.of(2023, 6, 1), LocalDate.of(2024, 6, 1), 
                2500.0, false, "CS-HMA", 15000, 4); // isOperational agora é false
        
        vManager.updateVehicle("CS-HMA", heliAtualizado);
        AppVehicle heliVerificacao = vManager.getVehicleById("CS-HMA");
        System.out.println(" -> Helicóptero operacional? " + heliVerificacao.isOperational());

        // 7. Testar Remoção (Delete) com Swap and Pop
        System.out.println("\n[*] A remover a VMER [99-ZZ-99]...");
        vManager.removeVehicle("99-ZZ-99");
        
        System.out.println("\n[*] Frota Final após remoção:");
        imprimirArray(vManager.getAllVehicles());
        
        System.out.println("\n=== FIM DOS TESTES ===");
    }

    /**
     * Método auxiliar para imprimir arrays de veículos de forma limpa,
     * evitando repetir o ciclo 'for' no código acima.
     */
    private static void imprimirArray(AppVehicle[] lista) {
        if (lista.length == 0) {
            System.out.println("    (Nenhuma viatura encontrada)");
            return;
        }
        for (int i = 0; i < lista.length; i++) {
            System.out.println("    - " + lista[i].toString());
        }
    }
}
