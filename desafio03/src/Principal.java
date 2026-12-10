import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Principal {
    public static void main(String[] args) throws Exception {
        //Criação da lista com estrutura ArrayList
        List<String> carros = new ArrayList<>();
        carros.add("Corvette");
        carros.add("Urus");
        carros.add("Fusca");
        carros.add("SW4");
        Collections.sort(carros);

        System.out.println("Lista com ArrayList: " + carros);

        carros = new LinkedList<>();
        carros.add("Corvette");
        carros.add("Urus");
        carros.add("Fusca");
        carros.add("SW4");
        Collections.sort(carros);
         System.out.println("Lista com LinkedList: " + carros);
    }
}
