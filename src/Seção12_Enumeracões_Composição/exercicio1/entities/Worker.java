package Seção12_Enumeracões_Composição.exercicio1.entities;

import Seção12_Enumeracões_Composição.exercicio1.entities.enums.WorkerLevel;

import java.util.ArrayList;
import java.util.List;

public class Worker {

    private String name;
    private WorkerLevel level;
    private Double baseSalary;
    private List<HourContract> contracts = new ArrayList<>();

    public Worker(){}

    public Worker(String name, WorkerLevel level, Double baseSalary) {
        this.name = name;
        this.level = level;
        this.baseSalary = baseSalary;
    }

    @Override
    public String toString() {
        return "Worker{" +
                "name='" + name + '\'' +
                ", level=" + level +
                ", baseSalary=" + baseSalary +
                ", contracts=" + contracts +
                '}';
    }



    public List<HourContract> getContracts() {
        return contracts;
    }

    public HourContract getContract(Integer index){
        return this.contracts.get(index);
    }

    public void setContract(HourContract contract){
        this.contracts.add(contract);
    }

    public void setContracts(List<HourContract> contracts) {
        this.contracts.addAll(contracts);
    }

    public void removeContract(HourContract contract){
        this.contracts.remove(contract);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public WorkerLevel getLevel() {
        return level;
    }

    public void setLevel(WorkerLevel level) {
        this.level = level;
    }

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
    }
}
