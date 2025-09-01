package colecoes;

import java.util.ArrayList;
import java.util.List;

public class Listas {
    public static void main(String[] args) {
        List<Usuario> meusUsuarios = new ArrayList<>();

        Usuario usuario1 = new Usuario("Jose");
        Usuario usuario2 = new Usuario("Maria");

        meusUsuarios.addAll(List.of(usuario1, usuario2));
        System.out.println(meusUsuarios);

    }
}
