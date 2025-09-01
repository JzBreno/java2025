package colecoes;
import java.util.Set;
import java.util.HashSet;

public class Set2 {
    public static void main(String[] args) {

       Set<String> meuSet = new HashSet<String>();
       meuSet.add("Brno");
       meuSet.add("teste");
       meuSet.add("teste2");
       meuSet.add("teste3");
       meuSet.add("teste4");

        meuSet.forEach(elemento -> {
                if(elemento.equals("teste2")){
                    System.out.println("achou teste2");
                }else{
                 System.out.println(elemento);
                 }
        });
    }
}
