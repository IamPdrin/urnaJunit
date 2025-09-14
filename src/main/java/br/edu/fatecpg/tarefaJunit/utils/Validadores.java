package br.edu.fatecpg.tarefaJunit.utils;

public class Validadores {

    public static String identificarPolitico(Integer numero){
        if (numero == 13){
            return "Lula";
        } else if (numero == 22){
            return "Bolsonaro";
        }
        return "desconhecido";
    }

    public static boolean isLula(String nome){
        if (nome.isEmpty()){
            return false;
        }
        return nome.equalsIgnoreCase("lula");
    }

    public static boolean isBolsonaro(String nome){
        if (nome.isEmpty()){
            return false;
        }
        return nome.equalsIgnoreCase("bolsonaro");
    }

    public static boolean isNumeroCandidatoValido(int numero) {
        return numero == 13 || numero == 22;
    }
}


