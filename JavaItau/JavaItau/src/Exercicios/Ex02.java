/*Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela
fórmula: área=lado X lado*/

package Exercicios;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Informe o tamanho do lado do quadrado: ");
        var lado = scanner.nextDouble();

        var area = lado * lado;

        System.out.println("A area do quadrado é: " + area);

        scanner.close();
    }
    
}
