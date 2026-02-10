import java.util.ArrayList;
import java.util.HashMap;

public class arraylista {
    public static void main(String[] args) {

        int[] teste = {6, 10, 14};

        if (teste[0] > 5) {
            System.out.println("E maior do que 5");
        }

        System.out.println("===================");

        int[] numeroTeste = {10, 20, 30};

        if (numeroTeste[1] == 10) {
            System.out.println("Numero correto");
        } else {
            System.out.println("Numero incorreto");
        }

        System.out.println("===================");

        ArrayList<Integer> lista = new ArrayList<>();
        lista.add(1);
        lista.add(2);
        lista.add(3);

        if (!lista.isEmpty()) {
            System.out.println(lista.get(0));
        }


        System.out.println("===================");

        ArrayList<Integer> contem = new ArrayList<>();

        contem.add(10);
        contem.add(29);
        contem.add(50);
        contem.add(84);

        if (contem.contains(10)) {
            System.out.println("Tem o numero 10");
        } else {
            System.out.println("Nao tem o numero 10");
        }

        System.out.println("===================");


        ArrayList<Integer> tamanho = new ArrayList<>();

        tamanho.add(1);
        tamanho.add(2);
        tamanho.add(3);
        tamanho.add(4);

        if (tamanho.size() == 0) {
            System.out.println("Lista vazia");
        } else if (tamanho.size() < 3) {
            System.out.println("Lista pequena");
        } else {
            System.out.println("Lista grande");
        }

        System.out.println("===================");

        ArrayList<Integer> remove = new ArrayList<>();

        remove.add(50);
        remove.add(84);
        remove.add(55);

        remove.remove(0);

        if (remove.size() == 2) {
            System.out.println("Removeu corretamente");
        }

        System.out.println("===================");


        HashMap<String, Integer> pessoas = new HashMap<>();

        pessoas.put("Flavio", 25);
        pessoas.put("Maria", 58);
        pessoas.put("Jose", 8);

        int idade = pessoas.get("Flavio");

        if (idade >= 18) {
            System.out.println("Maior de idade");
        } else {
            System.out.println("Menor de idade");
        }

        System.out.println("===================");

        HashMap<String, Integer> nomes = new HashMap<>();

        nomes.put("Elaine", 50);
        nomes.put("Carlos", 84);
        nomes.put("Fernado", 56);

        if (nomes.containsKey("Carlos")) {
            System.out.println("Carlos encontrado");
        } else {
            System.out.println("Carlos nao existe");
        }

        System.out.println("===================");


        ArrayList<Integer> listaE = new ArrayList<>();

        listaE.add(8);
        listaE.add(7);
        listaE.add(5);
        listaE.add(1);


        if (!listaE.isEmpty() && listaE.contains(5)) {
            System.out.println("condicao atendida");
        }

        System.out.println("===================");

        HashMap<String, Integer> chave = new HashMap<>();

        chave.put("Joao", 54);
        chave.put("Carlos", 71);
        chave.put("Felipe", 42);

        if (chave.containsKey("Joao") || chave.containsKey("Maria")) {
            System.out.println("usuario encontrado");
        }

    }

}

