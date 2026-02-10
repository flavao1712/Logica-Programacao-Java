public class senaose {
    public static void main(String[] args) {

        boolean dirtyCar = true;

        if (dirtyCar == true){
            System.out.println("Have it washed");
        }else{System.out.println("car is clean");}


        System.out.println("--------------");

        boolean hasEnergy = false;

        if (hasEnergy == true){
            System.out.println("Turn on computer");
        }else{System.out.println("Be without a computer");}

        System.out.println("--------------");

        boolean openDoor = false;

        if (openDoor == true){
            System.out.println("Close the door");
        }else{System.out.println("Door ok");}

        System.out.println("--------------");

        boolean temAgua = true;

        if (temAgua == true){
            System.out.println("Posso tomar banho");
        }else{System.out.println("Nao posso tomar banho");}

        System.out.println("--------------");

        boolean chegouNaHora = false;

        if (chegouNaHora == true){
            System.out.println("Pode entrar");
        }else{System.out.println("Espera no corredor");}

        System.out.println("--------------");

        boolean usuarioDigitouLogin = true;

        boolean usuarioExiste = true;

        boolean senhaCorreta = false;

        if (usuarioDigitouLogin != true){
            System.out.println("Faltou digitar o login");
        }else if (usuarioExiste != true){
            System.out.println("Usuario nao exite");
        }else if (senhaCorreta == true){
            System.out.println("Login ok");
        }else{
            System.out.println("Senha errada");
        }

        System.out.println("--------------");

        boolean digitouCartao = true;

        boolean cartaoValido = false;

        if (digitouCartao != true){
            System.out.println("Digite o cartao");
        } else if (cartaoValido == true) {
            System.out.println("Pagamneto aprovado");
        }else{
            System.out.println("Cartao invalido");
        }
        System.out.println("--------------");

        boolean aceitouTermos = false;

        boolean emailValido = true;

        if (aceitouTermos != true){
            System.out.println("Aceite os termos");
        }else if (emailValido == true){
            System.out.println("Pode acessar");
        }else{
            System.out.println("Email invalido");
        }

        System.out.println("--------------");

        boolean notificacaoAtiva = true;

        if(notificacaoAtiva == true){
            System.out.println("Enviar notificaçao");
        }else{
            System.out.println("Nao enviar notificaçao");
        }

        System.out.println("--------------");

        boolean digitouCpf = true;

        boolean cpfTem11 = false;

        boolean cpfValido = true;


        if (digitouCpf != true){
            System.out.println("Digite o cpf");
        }else if (cpfTem11 != true){
            System.out.println("Cpf incompleto");
        }else if (cpfValido == true){
            System.out.println("Ok pode entrar");
        }else{
            System.out.println("Senha errada");
        }


    }
}
