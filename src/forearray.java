import java.util.ArrayList;


public class forearray {
    public static void main(String[] args) {



ArrayList<String> cidade = new ArrayList<>();
        cidade.add("Arcos");
        cidade.add("Formiga");
        cidade.add("Lagoa");




        for (String c : cidade){

            System.out.println(c);
        }
        System.out.println(cidade.size());
        cidade.remove(1);
        System.out.println(cidade.size());


    }

}

