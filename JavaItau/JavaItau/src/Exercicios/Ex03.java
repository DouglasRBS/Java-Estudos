/*Escreva um código que receba a base e a altura de um retângulo, calcule sua área e exiba na tela
Fórmula: área = base x altura
*/

package Exercicios;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.println("Informe a base do retângulo: ");
        var base = scanner.nextDouble();

        System.out.println("Informe a altura do retângulo: ");
        var altura = scanner.nextDouble();

        var area = base * altura;

        System.out.println("A area  do retângulo é: " + area);

        scanner.close();
    }
    
}
