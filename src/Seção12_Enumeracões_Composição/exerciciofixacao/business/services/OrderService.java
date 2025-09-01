package Seção12_Enumeracões_Composição.exerciciofixacao.business.services;

import Seção12_Enumeracões_Composição.entities.Order;
import Seção12_Enumeracões_Composição.entities.enums.OrderStatus;
import Seção12_Enumeracões_Composição.exercicio1.entities.enums.WorkerLevel;

public class OrderService {

    public static void changeStatusOrder(Order order){
        if(order.getStatus() == OrderStatus.PENDING_PAYMENT){
            order.setStatus(OrderStatus.PROCESSING);
        }
        if(order.getStatus() == OrderStatus.PROCESSING){
            order.setStatus(OrderStatus.SHIPPED);
        }
        if(order.getStatus() == OrderStatus.SHIPPED) {
            order.setStatus(OrderStatus.DELIVERED);
        }
    }

}
