import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double num = sc.nextDouble();

        if (num == Math.floor(num)) {
            System.out.println(num + " é um número INTEIRO.");
        } else {
            System.out.println(num + " é um número DECIMAL.");
        }
    }
}
