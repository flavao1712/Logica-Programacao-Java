import java.util.Scanner;

public class outros {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite um número inteiro:  ");

    int numero = leitor.nextInt();

    if(numero % 2 == 0){
        System.out.println("O numero " + numero + " é PAR");
    }else{
        System.out.println("O numero " + numero + " é IMPAR.");
    }

  leitor.close();

    }
}
