package Seção12_Enumeracões_Composição.exercicio1.entities;

import java.time.LocalDate;
import java.util.Date;

public class HourContract {

    private LocalDate date;
    private Double valuePerHour;
    private Integer hoursWorked;

    public HourContract(LocalDate date, Double valuePerHour, Integer hoursWorked) {
        this.date = date;
        this.valuePerHour = valuePerHour;
        this.hoursWorked = hoursWorked;
    }

    public Double getToltalValue(){
        return this.valuePerHour * this.hoursWorked;
    }

    @Override
    public String toString() {
        return "HourContract{" +
                "date=" + date +
                ", valuePerHour=" + valuePerHour +
                ", hoursWorked=" + hoursWorked +
                '}';
    }

    public Double getValuePerHour() {
        return valuePerHour;
    }

    public void setValuePerHour(Double valuePerHour) {
        this.valuePerHour = valuePerHour;
    }

    public Integer getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(Integer hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
