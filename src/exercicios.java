public class exercicios {
    public static void main(String[] args) {

        boolean temCafe = false;

        if (!temCafe) {
            System.out.println("Deve beber agua");
        }

        System.out.println("================");

        boolean estaComFome = true;

        if (!estaComFome) {
            System.out.println("Voce nao esta com fome");
        } else {
            System.out.println("Pode comer");
        }

        System.out.println("================");

        boolean estaChovendo = false;

        if (!estaChovendo) {
            System.out.println("Nao pode sair de casa");
        } else {
            System.out.println("Pode sair de casa");
        }

        System.out.println("================");

        String nome = "flavio";

        if (nome.equalsIgnoreCase("Flavio")) {
            System.out.println("Ola " + nome + " tudo bem");
        } else {
            System.out.println("Vc nao e o flavio");
        }

        System.out.println("================");

        nome = "gustavo";

        if (!nome.equalsIgnoreCase("flavio")) {
            System.out.println("O nome nao e flavio");
        }

        System.out.println("================");

        String usuario = "admin";

        if (usuario.equalsIgnoreCase("admin") || usuario.equalsIgnoreCase("gerente")) {
            System.out.println("Acesso liberado");
        } else {
            System.out.println("Acesso negado");
        }

        System.out.println("================");


        usuario = "visitante";

        if (usuario.equalsIgnoreCase("visitante")) {
            System.out.println("Acesso negado");
        } else {
            System.out.println("Acesso liberado");
        }

        System.out.println("================");


        String periodo = "manha";

        if (periodo.equalsIgnoreCase("manha")) {
            System.out.println("Esta de manha");
        } else if (periodo.equalsIgnoreCase("tarde")) {
            System.out.println("Esta de tarde");
        } else {
            System.out.println("Esta de noite");
        }


        System.out.println("================");

        boolean temIngresso = false;

        if (!temIngresso) {
            System.out.println("Pode entra no evento");
        } else {
            System.out.println("Nao pode entra no evento");
        }


        System.out.println("================");

        boolean estaLogado = false;

        if (!estaLogado) {
            System.out.println("Fazer o login");
        } else {
            System.out.println("Esta logado");
        }

        System.out.println("================");


        nome = "Roberto";

        if (nome.equalsIgnoreCase("roberto") || nome.equalsIgnoreCase("Flavio")) {
            System.out.println("o nome é " + nome);
        } else {
            System.out.println("erro");
        }

        System.out.println("================");


        String produto = "TV";

        if (produto.equalsIgnoreCase("tv")) {
            System.out.println("O produto escolhido foi a TV");
        } else {
            System.out.println("Ainda escolhendo");
        }

        System.out.println("================");


        boolean temCartao = true;
        boolean temsaldo = false;

        if (temCartao && !temsaldo) {
            System.out.println("Foi aprovado");
        } else {
            System.out.println("Foi reprovado");
        }

        System.out.println("================");

        boolean ativo = true;

        if (!ativo) {
            System.out.println("O usuário esta ativo");
        } else {
            System.out.println("O usuário nao esta ativo");
        }


        System.out.println("================");

        nome = "Roberto";
        boolean temCadastro = true;

        if (nome.equalsIgnoreCase("roberto") && temCadastro) {
            System.out.println("BEM VINDO");
        } else {
            System.out.println("Acesso negado");
        }


    }
}
