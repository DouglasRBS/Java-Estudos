import java.util.Scanner;

public class car {
    public static void main(String[] args) throws Exception {
        var scanner = new Scanner(System.in);
        System.out.println("Quantos anos voçe tem? ");
        var age = scanner.nextInt();
        System.out.println("Voçe é emancipado? ");
        var isEmancipated = scanner.nextBoolean();
        var canDrive = age >= 18 || (isEmancipated && age >= 16);

        System.out.printf("Voçe pode dirigir? (%s) \n", canDrive);

        scanner.close();
    }
}
