package Seção12_Enumeracões_Composição.exercicio1.services;

import Seção12_Enumeracões_Composição.exercicio1.entities.HourContract;
import Seção12_Enumeracões_Composição.exercicio1.entities.Worker;

import java.util.List;

public class WorkerService {

    public static Double income(Worker worker, Integer year, Integer month){
        List<HourContract> contracts = worker.getContracts().stream()
                .filter(contract -> contract.getDate().getYear() == year && contract.getDate().getMonth().getValue() == month)
                .toList();

        return contracts.stream()
                .mapToDouble(HourContract::getToltalValue)
                .sum();
    }

}
