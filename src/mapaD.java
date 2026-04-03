import javax.xml.transform.Source;
import java.util.HashMap;

public class mapaD {
    public static void main(String[] args) {


        System.out.println("=========1========");

        HashMap<String, Integer> Nomes = new HashMap<>();
        Nomes.put("Carlos", 40);
        Nomes.put("Ana", 22);
        Nomes.put("Lucas", 18);

        System.out.println(Nomes);
        System.out.println(Nomes.get("Ana"));

        System.out.println("========2=========");

        HashMap<String, Integer> Remover = new HashMap<>();
        Remover.put("Notebook", 3000);
        Remover.put("Celular", 1500);
        Remover.put("TV", 2500);

        Remover.remove("Celular", 1500);
        // System.out.println(Remover.remove("Celular"));
        System.out.println(Remover);

        System.out.println("========3==4========");

        HashMap<String, Integer> Pais = new HashMap<>();
        Pais.put("Brasil", 210);
        Pais.put("EUA", 330);
        Pais.put("Japão", 110);

        if (Pais.containsKey("Brasil")) {
            System.out.println("Pais encontrado");
            if (Pais.containsValue(330)) {
                System.out.println("População encontrada");
            }
        }

        System.out.println("========5==========");

        HashMap<String, Integer> ValorInexistente = new HashMap<>();
        ValorInexistente.put("Joao", 20);
        ValorInexistente.put("Maria", 30);

        System.out.println(ValorInexistente.get("Pedro"));


        System.out.println("==========6========");

        HashMap<String, Integer> TamanhoDaLista = new HashMap<>();
        TamanhoDaLista.put("Cachorro", 20);
        TamanhoDaLista.put("Gato", 40);
        TamanhoDaLista.put("Peixe", 320);
        TamanhoDaLista.put("Tatu", 10);

        System.out.println(TamanhoDaLista.size());

        System.out.println("========7==========");

        HashMap<String, Integer> Sobrescrever = new HashMap<>();
        Sobrescrever.put("Produto", 100);
        Sobrescrever.put("Produto", 200);

        System.out.println(Sobrescrever);


        System.out.println("========8==========");

        HashMap<String, Integer> algoQueNaoExiste = new HashMap<>();

        algoQueNaoExiste.put("A", 1);
        algoQueNaoExiste .put("B" , 2);

        algoQueNaoExiste.remove("C");


        System.out.println("========9==========");

        HashMap<String, Integer> LimparMapa = new HashMap<>();

        LimparMapa.put("a", 3);
        LimparMapa.put("b",5);
        LimparMapa.put("c",8);

        LimparMapa.clear();


        System.out.println("========10==========");

        HashMap<String, Integer> FluxoCompleto = new HashMap<>();

        FluxoCompleto.put("João" , 7);
        FluxoCompleto.put("Maria" , 9);
        FluxoCompleto.put("Pedro" , 5);

        System.out.println("A nota do joao e " + FluxoCompleto.get("João"));

        FluxoCompleto.remove("Pedro");

        System.out.println(FluxoCompleto);

        if (FluxoCompleto.containsKey("Maria")){
            System.out.println("A Maria existe");
        }

        System.out.println(FluxoCompleto.size());

        FluxoCompleto.clear();

        System.out.println(FluxoCompleto);



    }
}
