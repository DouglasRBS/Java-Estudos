/*Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos"

*/

package Exercicios;

import java.time.OffsetDateTime;
import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {

    var baseyear = OffsetDateTime.now().getYear();
    var scanner = new Scanner(System.in);
    System.out.println("Informe o seu nome: ");
    var name = scanner.next();
    System.out.println("Informe o seu ano de nascimento: ");
    var year = scanner.nextInt();
    var age = baseyear - year;
    System.out.printf("Olá %s voçe tem %s anos \n", name, age);

    scanner.close();

    }
}
