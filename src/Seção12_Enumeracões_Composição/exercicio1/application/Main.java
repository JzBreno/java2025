package Seção12_Enumeracões_Composição.exercicio1.application;

import Seção12_Enumeracões_Composição.exercicio1.entities.Department;
import Seção12_Enumeracões_Composição.exercicio1.entities.HourContract;
import Seção12_Enumeracões_Composição.exercicio1.entities.Worker;
import Seção12_Enumeracões_Composição.exercicio1.entities.enums.WorkerLevel;
import Seção12_Enumeracões_Composição.exercicio1.services.WorkerService;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Department department = new Department("Design");
        Worker worker = new Worker("Alex", WorkerLevel.MID_LEVEL, 1200.00);
        LocalDate data1 = LocalDate.parse("2021-01-01");
        HourContract contract1 = new HourContract(data1, worker.getBaseSalary(), 24);
        LocalDate data2 = LocalDate.parse("2021-02-06");
        HourContract contract2 = new HourContract(data2, worker.getBaseSalary(), 80);
        LocalDate data3 = LocalDate.parse("2021-01-07");
        HourContract contract3 = new HourContract(data3, worker.getBaseSalary(), 30);
        worker.setContracts(List.of(contract1, contract2, contract3));
        System.out.println(WorkerService.income(worker, 2021, 1));


    }
}
