import java.util.ArrayList;

public class exerciciosarrays {
    public static void main(String[] args) {

        int[] numero = {3, 8, 12};

        for (int teste : numero) {
            if (teste > 5) {
                System.out.println(teste);
            }
        }

        System.out.println("======================");


        int[] valores = {2, 4, 6, 8};


        for(int i =  0; i < valores.length; i++){
            System.out.println("Posição " + i + " valor " + valores[i]);
        }

        System.out.println("======================");

        int[] notas = {5, 7, 3};

        for(int t : notas){
            if(t >= 6){
                System.out.println(t);
            }
        }

        System.out.println("======================");

        ArrayList<Integer> idades = new ArrayList<>();
        idades.add(15);
        idades.add(22);
        idades.add(30);

        for(Integer age : idades){
            if (age > 18){
                System.out.println(age);
            }
        }

        System.out.println("======================");






    }
}
