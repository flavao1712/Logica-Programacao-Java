package br.com.talentorapido;

public class vazio {

    public static void main(String[] args) {


        boolean temCafe = false;

        if (!temCafe) {
            System.out.println("deve tomar agua");
        }

        System.out.println("------------------");

        //comparar texto ignorando maiusculo e minusculo

        String nome = "gustavo";

        if (nome == "flavio"){
            System.out.println("é o flávio, beleza cara?");
        } else {
            System.out.println("nao é o flavio pq está com a letra maiuscula");
        }

        System.out.println("------------------");

        //melhor forma de comparar texto ignorando maiusculo e minusculo

        if(nome.equalsIgnoreCase("flavio")){
            System.out.println("é o flávio, beleza cara?");
        } else {
            System.out.println("nao é o flavio pq está com a letra maiuscula");
        }

        System.out.println("---------concatenacao (juntar um texto com o outro)---------");

        System.out.println(nome);

        if(nome.equalsIgnoreCase("flavio") || nome.equalsIgnoreCase("roberto")){
            System.out.println("é o " + nome + " , beleza cara?");
        } else {
            System.out.println("nao é o flavio nem o Roberto pq está com a letra maiuscula");
        }

        System.out.println("------------------");

        if(nome.equalsIgnoreCase("flavio")){
            System.out.println("é o flávio, beleza cara?");
        } else if(!nome.equalsIgnoreCase("roberto")){
            System.out.println("é o robert, beleza cara?");
        } else {
            System.out.println("nao é o flavio pq está com a letra maiuscula");
        }
        System.out.println("------------------");

        if(!false) {
            System.out.println("sao diferentes");
        }




    }

}