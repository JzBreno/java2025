package colecoes;

import java.util.LinkedList;
import java.util.Queue;

public class Fila {
    public static void main(String[] args) {
        Queue<String> fila = new LinkedList<>();

//        add e offer adicionam elemento na fila
        System.out.println(fila.add("Ana"));
        System.out.println(fila.offer("Breno"));

//        quando a fila estiver vazia o peek retorna um boolean e o element lanca uma excecao
        System.out.println(fila.peek());

        try{
            System.out.println(fila.element());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

//        fila.size();
//        fila.isEmpty();
//        fila.clear();
//        fila.remove(); lanca uma excesaao se vazia
//        retorna o ultimo da fila e retorna
//        fila.poll() lanca um false se vazia
//        fila.contains("Breno");
        fila.forEach(System.out::println);
    }
}
