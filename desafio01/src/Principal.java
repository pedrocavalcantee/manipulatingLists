import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Principal {
    public static void main(String[] args) throws Exception {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(45);
        numeros.add(22);
        numeros.add(35);
        numeros.add(64);
        numeros.add(12);
        numeros.add(67);
        numeros.add(13);
        System.out.println("Lista de números sem ordem: " + numeros);

        Collections.sort(numeros);
        System.out.println("Lista de números ordenada: " + numeros);
    }
}
