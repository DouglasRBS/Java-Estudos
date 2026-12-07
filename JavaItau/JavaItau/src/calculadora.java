import java.util.Scanner;

public class calculadora {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("informe o primeiro numero: ");
        var value1 = scanner.nextInt();

        System.out.println("Informe o segundo numero: ");
        var value2 = scanner.nextInt();

        System.out.printf("%s + %s = %s\n", value1, value2, value1 + value2);
        
        scanner.close();
    }
}
