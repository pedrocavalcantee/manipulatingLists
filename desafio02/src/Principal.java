import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Principal {
    public static void main(String[] args) {


        Titulo pessoa1 = new Titulo();
            pessoa1.setNome("João");


         Titulo pessoa2 = new Titulo();
            pessoa2.setNome("Mário");


         Titulo pessoa3 = new Titulo();
            pessoa3.setNome("Neivaldo");


         Titulo pessoa4 = new Titulo();
            pessoa4.setNome("Flávio");


        List<Titulo> nomes = new ArrayList<>();
        nomes.add(pessoa1);
        nomes.add(pessoa2);
        nomes.add(pessoa3);
        nomes.add(pessoa4);
        System.out.println("Lista desordenada: " + nomes);


        Collections.sort(nomes);
        System.out.println("Lista em ordem alfabética: " + nomes);
    }
}





