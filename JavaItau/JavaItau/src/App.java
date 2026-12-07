import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ola, informe o seu nome: ");
        String name = scanner.next();
        
        System.out.println("Informe sua idade: ");
        int age = scanner.nextInt();

        System.out.printf("Ola %s sua idade é: %s \n", name, age);

        scanner.close();
    }
}
