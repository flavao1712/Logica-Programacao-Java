public class sinaleou {
    public static void main(String[] args) {

        //NIVEL 1 — LEITURA BASICA (AND)

        boolean temCafe = true;
        boolean estaComFome = true;

        if (temCafe && estaComFome) {
            System.out.println("Pode tomar cafe");
        } else {
            System.out.println("Nao pode tomar cafe");
        }

        System.out.println("----------------");

        boolean carroLigado = false;
        boolean temGasolina = false;

        if (carroLigado && temGasolina) {
            System.out.println("Pode dirigir");
        } else {
            System.out.println("Nao pode dirigir");
        }

        System.out.println("----------------");

        boolean temInternet = true;
        boolean wifiFunciona = true;

        if (temInternet && wifiFunciona) {
            System.out.println("Pode assistir video");
        } else {
            System.out.println("Sem internet");
        }

        System.out.println("----------------");

        boolean temSenha = true;
        boolean senhaCorreta = true;

        if (temSenha && senhaCorreta) {
            System.out.println("Longin permitido");
        } else {
            System.out.println("Longin negado");
        }


        System.out.println("----------------");

        boolean temAgua = true;
        boolean temEnergia = true;

        if (temAgua && temEnergia) {
            System.out.println("Pode tomar banho");
        } else {
            System.out.println("Nao pode tomar banho");
        }


        System.out.println("----------------");
        //NIVEL 2 — LEITURA BASICA (OR)

        boolean temDinheiro = true;
        boolean temCartao = false;

        if (temDinheiro || temCartao) {
            System.out.println("Pode pagar");
        } else {
            System.out.println("Nao pode pagar");
        }

        System.out.println("----------------");

        boolean temIngresso = true;
        boolean eventoAberto = false;

        if (temIngresso || eventoAberto) {
            System.out.println("Pode entrar");
        } else {
            System.out.println("Entrada negada");
        }

        System.out.println("----------------");

        boolean homeOffice = false;
        boolean diaUtil = true;

        if (homeOffice || diaUtil) {
            System.out.println("Dia de trabalhar");
        } else {
            System.out.println("Dia de descanso");
        }

        System.out.println("----------------");

        boolean temRG = true;
        boolean temCPF = true;

        if (temRG || temCPF) {
            System.out.println("Documento aceito");
        } else {
            System.out.println("Documento recusado");
        }


        System.out.println("---------------------------------------------------esse 10 pode mudar para &&");

        boolean temBola = true;
        boolean temCampo = true;

        if (temBola && temCampo) {
            System.out.println("Pode jogar");
        } else {
            System.out.println("Nao pode jogar");
        }

        //NIVEL 3 — AND + OR (confunde iniciante)

        System.out.println("----------------");

        boolean carroAudi = true;
        boolean corPreta = false;
        boolean rodaPreta = true;

        if (carroAudi && corPreta || rodaPreta) {
            System.out.println("Pode compra");
        } else {
            System.out.println("Nao pode compra");
        }


        System.out.println("----------------");

        temAgua = true;
        temEnergia = true;
        boolean chuveiroEletrico = true;

        if (temAgua && temEnergia || chuveiroEletrico) {
            System.out.println("Pode tomar banho");
        } else {
            System.out.println("Nao pode tomer banho");
        }


        System.out.println("----------------");

        boolean temCelular = true;
        temInternet = true;
        boolean temNotebook = true;

        if (temCelular && temInternet || temNotebook) {
            System.out.println("Pode acessar o sistema");
        } else {
            System.out.println("Nao pode acessar o sistema ");
        }

        System.out.println("----------------");

        boolean temChave = true;
        boolean portaAberta = false;
        boolean temControle = true;

        if (temChave && portaAberta || temControle) {
            System.out.println("Pode entra na casa");
        } else {
            System.out.println("Nao pode entra na casa");
        }

        //NIVEL 4 — IF / ELSE IF / ELSE (muito importante)

        System.out.println("----------------");

        carroAudi = false;
        boolean carroBMW = true;
        boolean carroFIAT = false;

        if (carroAudi) {
            System.out.println("Carro premium");
        } else if (carroBMW) {
            System.out.println("Carro premium");
        } else if (carroFIAT) {
            System.out.println("Carro popular");
        } else {
            System.out.println("Procurar outro carro");
        }

        System.out.println("----------------");

        temCafe = false;
        boolean temCha = false;
        boolean temSuco = true;

        if (temCafe) {
            System.out.println("Tomar cafe");
        } else if (temCha) {
            System.out.println("Tomar chá");
        } else if (temSuco) {
            System.out.println("Tomar suco");
        } else {
            System.out.println("Sem bebida");
        }

        System.out.println("----------------");

        senhaCorreta = true;
        boolean loginSocial = true;


        if (senhaCorreta) {
            System.out.println("Login normal");
        } else if (loginSocial) {
            System.out.println("Login social");
        } else {
            System.out.println("Acesso negado");
        }

        System.out.println("----------------");

        temIngresso = true;
        boolean vip = true;
        eventoAberto = false;

        if (temIngresso && vip) {
            System.out.println("Entrada vip");
        } else if (eventoAberto) {
            System.out.println("Entrada liberada");
        } else {
            System.out.println("Entrada negada");
        }

        System.out.println("----------------");

        diaUtil = false;
        homeOffice = false;
        boolean feriado = false;

        if (diaUtil && homeOffice) {
            System.out.println("Trabalhando em casa");
        } else if (feriado) {
            System.out.println("Descanso");
        } else {
            System.out.println("Rotina normal");
        }

    }

}