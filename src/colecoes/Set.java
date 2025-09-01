package colecoes;

import java.util.HashSet;

public class Set {
    public static void main(String[] args) {
        HashSet meuhash = new HashSet();
        meuhash.add("Brneo");
        meuhash.add(true);
        meuhash.add(10);
        meuhash.add(10.5);
        meuhash.add('a');

        System.out.println(meuhash);

    }
}
