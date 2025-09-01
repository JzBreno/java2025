package Seção12_Enumeracões_Composição.application;

import Seção12_Enumeracões_Composição.entities.Order;
import Seção12_Enumeracões_Composição.entities.enums.OrderStatus;

import java.util.Date;

public class main {
    public static void main(String[] args) {

//        instanciando classe order com seu enum
        Order order = new Order(1,new Date(), OrderStatus.DELIVERED);
//        instanciando enum com string
        OrderStatus os1 = OrderStatus.valueOf("SHIPPED");
        Order order2 = new Order(1,new Date(), os1);

        System.out.println(order);
        System.out.println(order2);
    }
}
