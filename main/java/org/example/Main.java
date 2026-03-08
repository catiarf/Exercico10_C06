package org.example;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {

        Scanner key = new Scanner(System.in);

        int inteira,meia;
        String valorInteiro,valorMeia;

        System.out.println("Entre com a quantidade de ingressos inteiros vendidos");
        inteira = key.nextInt();
        System.out.println("Entre com a quantidade de ingressos meia vendidos");
        meia = key.nextInt();

        key.nextLine();
        System.out.println("Entre com o valor dos ingressos inteiros");
        valorInteiro = key.nextLine();
        float valorInteiro2 = Float.parseFloat(valorInteiro.replace(",", "."));

        System.out.println("Entre com o valor dos ingressos meia");
        valorMeia = key.nextLine();
        float valorMeia2 = Float.parseFloat(valorMeia.replace(",","."));

        float totalInteira = inteira * valorInteiro2;
        float totalMeia = meia * valorMeia2;
        float totalSessao = totalMeia + totalInteira;
        float media = totalSessao / (inteira + meia);

        System.out.printf("Valor total de ingressos Inteiro: %.2f\n", totalInteira);
        System.out.printf("Valor total de ingressos Meia: %.2f\n", totalMeia);
        System.out.printf("Valor total da sessão %.2f\n" , totalSessao);
        System.out.printf("Media dos ingressos %.2f\n" , media);

    }
}