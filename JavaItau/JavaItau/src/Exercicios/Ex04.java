/*
Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas */

package Exercicios;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.print("Informe o nome da primeira pessoa: ");
        var nome1 = scanner.nextLine();

        System.out.print("Informe a idade da primeira pessoa: ");
        var idade1 = scanner.nextInt();

        scanner.nextLine(); 

        System.out.print("Informe o nome da segunda pessoa: ");
        var nome2 = scanner.nextLine();

        System.out.print("Informe a idade da segunda pessoa: ");
        var idade2 = scanner.nextInt();

        var diferenca = Math.abs(idade1 - idade2);

        System.out.println("A diferença de idade entre " + nome1 + " e " + nome2 + " é de " + diferenca + " anos.");

        scanner.close();
    }
    
}
