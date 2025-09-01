package Seção12_Enumeracões_Composição.exerciciofixacao.entities;

import Seção12_Enumeracões_Composição.entities.enums.OrderStatus;

import java.time.LocalDate;

public class Order {

    private LocalDate dateMoment;
    private OrderStatus status = OrderStatus.PENDING_PAYMENT;

    public Order(LocalDate dateMoment, OrderStatus status) {
        this.dateMoment = dateMoment;
        this.status = status;
    }



    public LocalDate getDateMoment() {
        return dateMoment;
    }

    public void setDateMoment(LocalDate dateMoment) {
        this.dateMoment = dateMoment;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
