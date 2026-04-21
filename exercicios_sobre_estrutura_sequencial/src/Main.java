import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // Exercício 01
        int x, y;

        x = sc.nextInt();
        y = sc.nextInt();

        System.out.println("SOMA: " + (x + y));

        // Exercício 02
        double z = sc.nextDouble();

        System.out.printf("A=%.4f%n", (3.14159 * Math.pow(z, 2)));

        // Exercício 03
        int a, b, c, d;

        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        d = sc.nextInt();

        System.out.println("DIFERENCA = " + (a * b - c * d));

        // Exercício 04
        int number, hours;
        double perHour;

        number = sc.nextInt();
        hours = sc.nextInt();
        perHour = sc.nextFloat();

        System.out.printf("NUMBER = %d%nSALARY = U$ %.2f%n", number, hours * perHour);

        // Exercício 5
        int cod1, qty1, cod2, qty2;
        float price1, price2;

        cod1 = sc.nextInt();
        qty1 = sc.nextInt();
        price1 = sc.nextFloat();
        cod2 = sc.nextInt();
        qty2 = sc.nextInt();
        price2 = sc.nextFloat();

        System.out.printf("VALOR A PAGAR: R$ %.2f%n", (qty1 * price1 + qty2 * price2));

        // Exercício 06
        double A, B, C;

        A = sc.nextDouble();
        B = sc.nextDouble();
        C = sc.nextDouble();

        System.out.printf("TRIANGULO: %.3f%n", (A * C / 2));
        System.out.printf("CIRCULO: %.3f%n", (3.14159 * Math.pow(C, 2)));
        System.out.printf("TRAPEZIO: %.3f%n", ((A + B) * C / 2));
        System.out.printf("QUADRADO: %.3f%n", (Math.pow(B, 2)));
        System.out.printf("RETANGULO: %.3f%n", (A * B));

        sc.close();
    }
}
