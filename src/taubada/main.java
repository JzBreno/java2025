package taubada;

import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {

        List<Integer> numeros = new ArrayList<>();
        numeros.addAll(List.of(1,2,3,4,5,6,7,8,9,10));

       numeros.forEach(numero -> {
           for(int i =1; i<= 10; i++){
               System.out.println(numero+"x"+i+"="+numero * i);
           };
           System.out.println(" ");
       });


    }
}
